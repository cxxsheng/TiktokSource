package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ControlResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.ActionData;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.util.Mutex;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class Action {
    public Node actionNode;
    public CommandExecuteStatus commandExecuteStatus;
    public String localHostAddress;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public Mutex mutex;
    public String requestHostAddress;
    public Node serviceNode;
    public UPnPStatus upnpStatus;
    public Object userData;

    private Node getServiceNode() {
        return this.serviceNode;
    }

    public Node getActionNode() {
        return this.actionNode;
    }

    public CommandExecuteStatus getCommandExecuteStatus() {
        return this.commandExecuteStatus;
    }

    public String getRequestHostAddress() {
        return this.requestHostAddress;
    }

    public UPnPStatus getStatus() {
        return this.upnpStatus;
    }

    public Object getUserData() {
        return this.userData;
    }

    public void lock() {
        this.mutex.lock();
    }

    public void unlock() {
        this.mutex.unlock();
    }

    private ControlResponse getControlResponse() {
        return getActionData().getControlResponse();
    }

    public ActionListener getActionListener() {
        return getActionData().getActionListener();
    }

    public UPnPStatus getControlStatus() {
        return getControlResponse().getUPnPError();
    }

    public String getName() {
        return getActionNode().getNodeValue("name");
    }

    public Service getService() {
        return new Service(this.mCastContext, getServiceNode());
    }

    private void clearOutputAgumentValues() {
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            if (argument.isOutDirection()) {
                argument.setValue("");
            }
        }
    }

    private ActionData getActionData() {
        Node actionNode = getActionNode();
        ActionData actionData = (ActionData) actionNode.getUserData();
        if (actionData == null) {
            ActionData actionData2 = new ActionData();
            actionNode.setUserData(actionData2);
            actionData2.setNode(actionNode);
            return actionData2;
        }
        return actionData;
    }

    public ArgumentList getArgumentList() {
        ArgumentList argumentList = new ArgumentList(this.mCastContext);
        Node node = getActionNode().getNode("argumentList");
        if (node == null) {
            return argumentList;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (Argument.isArgumentNode(node2)) {
                argumentList.add(new Argument(this.mCastContext, getServiceNode(), node2));
            }
        }
        return argumentList;
    }

    public ArgumentList getInputArgumentList() {
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        ArgumentList argumentList2 = new ArgumentList(this.mCastContext);
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            if (argument.isInDirection()) {
                argumentList2.add(argument);
            }
        }
        return argumentList2;
    }

    public ArgumentList getOutputArgumentList() {
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        ArgumentList argumentList2 = new ArgumentList(this.mCastContext);
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            if (argument.isOutDirection()) {
                argumentList2.add(argument);
            }
        }
        return argumentList2;
    }

    public void print() {
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Action : ");
        sb.append(getName());
        printStream.println(StringBuilderCache.release(sb));
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            String name = argument.getName();
            String value = argument.getValue();
            String direction = argument.getDirection();
            PrintStream printStream2 = System.out;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" [");
            sb2.append(i);
            sb2.append("] = ");
            sb2.append(direction);
            sb2.append(", ");
            sb2.append(name);
            sb2.append(", ");
            sb2.append(value);
            printStream2.println(StringBuilderCache.release(sb2));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Action:");
        sb.append(getName());
        sb.append("{");
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            String name = argument.getName();
            String value = argument.getValue();
            String direction = argument.getDirection();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" [");
            sb2.append(i);
            sb2.append("] = ");
            sb2.append(direction);
            sb2.append(", ");
            sb2.append(name);
            sb2.append(", ");
            sb2.append(value);
            sb2.append(";");
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append("}");
        return sb.toString();
    }

    public boolean postControlAction() throws JSONException {
        ArgumentList argumentList = getArgumentList();
        ArgumentList inputArgumentList = getInputArgumentList();
        ActionRequest actionRequest = new ActionRequest(this.mCastContext);
        actionRequest.setRequest(this, inputArgumentList);
        boolean zShouldTrackAction = Utils.shouldTrackAction(actionRequest.getActionName());
        if (zShouldTrackAction) {
            this.mMonitor.sendAction(actionRequest.getActionName(), actionRequest.getHeader(), actionRequest.getContentString());
        }
        ActionResponse actionResponsePost = actionRequest.post();
        if (zShouldTrackAction) {
            this.mMonitor.receiveActionResponse(actionResponsePost.getStatusLineString(), actionResponsePost.getHeaderString(), actionResponsePost.getContentString());
        }
        setControlResponse(actionResponsePost);
        setCommandExecuteStatus(actionResponsePost.getCommandExecuteStatus());
        setStatus(actionResponsePost.getStatusCode());
        if (!actionResponsePost.isSuccessful()) {
            return false;
        }
        try {
            argumentList.setResArgs(actionResponsePost.getResponse());
            return true;
        } catch (Exception e) {
            this.mLogger.d("postControlAction", e.getMessage());
            setStatus(402, "Action succesfully delivered but invalid arguments returned.");
            return false;
        }
    }

    public void setCommandExecuteStatus(CommandExecuteStatus commandExecuteStatus) {
        this.commandExecuteStatus = commandExecuteStatus;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    private void setControlResponse(ControlResponse controlResponse) {
        getActionData().setControlResponse(controlResponse);
    }

    public void setActionListener(ActionListener actionListener) {
        getActionData().setActionListener(actionListener);
    }

    public void setArgumentValues(ArgumentList argumentList) {
        getArgumentList().set(argumentList);
    }

    public void setInArgumentValues(ArgumentList argumentList) {
        getArgumentList().setReqArgs(argumentList);
    }

    public void setOutArgumentValues(ArgumentList argumentList) {
        getArgumentList().setResArgs(argumentList);
    }

    public void setStatus(int i) {
        setStatus(i, UPnPStatus.code2String(i));
    }

    public static boolean isActionNode(Node node) {
        return "action".equals(node.getName());
    }

    public int getArgumentIntegerValue(String str) {
        Argument argument = getArgument(str);
        if (argument == null) {
            return 0;
        }
        return argument.getIntegerValue();
    }

    public String getArgumentValue(String str) {
        Argument argument = getArgument(str);
        if (argument == null) {
            return "";
        }
        return argument.getValue();
    }

    public void setName(String str) {
        getActionNode().setNode("name", str);
    }

    public void setService(Service service) {
        this.serviceNode = service.getServiceNode();
        Iterator it = getArgumentList().iterator();
        while (it.hasNext()) {
            ((Argument) it.next()).setService(service);
        }
    }

    public Argument getArgument(String str) {
        ArgumentList argumentList = getArgumentList();
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            String name = argument.getName();
            if (name != null && str.equals(name)) {
                return argument;
            }
        }
        return null;
    }

    public void setArgumentList(ArgumentList argumentList) {
        Node node = getActionNode().getNode("argumentList");
        if (node == null) {
            node = new Node("argumentList");
            getActionNode().addNode(node);
        } else {
            node.removeAllNodes();
        }
        Iterator it = argumentList.iterator();
        while (it.hasNext()) {
            Argument argument = (Argument) it.next();
            argument.setService(getService());
            node.addNode(argument.getArgumentNode());
        }
    }

    public boolean performActionListener(ActionRequest actionRequest) {
        ActionListener actionListener = getActionListener();
        if (actionListener == null) {
            return false;
        }
        ActionResponse actionResponse = new ActionResponse(this.mCastContext);
        setStatus(401);
        clearOutputAgumentValues();
        this.requestHostAddress = actionRequest.getRemoteAddress();
        this.localHostAddress = actionRequest.getLocalAddress();
        if (actionListener.actionControlReceived(this)) {
            actionResponse.setResponse(this);
        } else {
            UPnPStatus status = getStatus();
            actionResponse.setFaultResponse(status.getCode(), status.getDescription());
        }
        if (Debug.isOn()) {
            actionResponse.print();
        }
        actionRequest.post(actionResponse);
        return true;
    }

    public void setArgumentValue(String str, int i) {
        setArgumentValue(str, Integer.toString(i));
    }

    public void setArgumentValue(String str, String str2) {
        Argument argument = getArgument(str);
        if (argument == null) {
            return;
        }
        argument.setValue(str2);
    }

    public void setStatus(int i, String str) {
        this.upnpStatus.setCode(i);
        this.upnpStatus.setDescription(str);
    }

    public Action(ContextManager.CastContext castContext, Action action) {
        this.requestHostAddress = "";
        this.localHostAddress = "";
        this.mutex = new Mutex();
        this.upnpStatus = new UPnPStatus();
        this.commandExecuteStatus = new CommandExecuteStatus();
        this.userData = null;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.serviceNode = action.getServiceNode();
        this.actionNode = action.getActionNode();
    }

    public boolean postControlAction(String str, int i) {
        ArgumentList argumentList = getArgumentList();
        ArgumentList inputArgumentList = getInputArgumentList();
        ActionRequest actionRequest = new ActionRequest(this.mCastContext);
        actionRequest.setRequest(this, inputArgumentList);
        ActionResponse actionResponseRetryPost = actionRequest.retryPost(str, i);
        setControlResponse(actionResponseRetryPost);
        setCommandExecuteStatus(actionResponseRetryPost.getCommandExecuteStatus());
        setStatus(actionResponseRetryPost.getStatusCode());
        if (!actionResponseRetryPost.isSuccessful()) {
            return false;
        }
        try {
            argumentList.setResArgs(actionResponseRetryPost.getResponse());
            return true;
        } catch (Exception e) {
            this.mLogger.d("postControlAction", e.getMessage());
            setStatus(402, "Action succesfully delivered but invalid arguments returned.");
            return false;
        }
    }

    public Action(ContextManager.CastContext castContext, Node node) {
        this.requestHostAddress = "";
        this.localHostAddress = "";
        this.mutex = new Mutex();
        this.upnpStatus = new UPnPStatus();
        this.commandExecuteStatus = new CommandExecuteStatus();
        this.userData = null;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.serviceNode = node;
        this.actionNode = new Node("action");
    }

    public Action(ContextManager.CastContext castContext, Node node, Node node2) {
        this.requestHostAddress = "";
        this.localHostAddress = "";
        this.mutex = new Mutex();
        this.upnpStatus = new UPnPStatus();
        this.commandExecuteStatus = new CommandExecuteStatus();
        this.userData = null;
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.serviceNode = node;
        this.actionNode = node2;
    }
}
