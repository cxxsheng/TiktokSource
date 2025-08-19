package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.NodeData;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.StateVariableData;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class StateVariable extends NodeData {
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public Node serviceNode;
    public Node stateVariableNode;
    public UPnPStatus upnpStatus;
    public Object userData;

    public Node getServiceNode() {
        return this.serviceNode;
    }

    public Node getStateVariableNode() {
        return this.stateVariableNode;
    }

    public UPnPStatus getStatus() {
        return this.upnpStatus;
    }

    public Object getUserData() {
        return this.userData;
    }

    public String getDataType() {
        return getStateVariableNode().getNodeValue("dataType");
    }

    public String getDefaultValue() {
        return getStateVariableNode().getNodeValue("defaultValue");
    }

    public String getName() {
        return getStateVariableNode().getNodeValue("name");
    }

    public QueryListener getQueryListener() {
        return getStateVariableData().getQueryListener();
    }

    public QueryResponse getQueryResponse() {
        return getStateVariableData().getQueryResponse();
    }

    public UPnPStatus getQueryStatus() {
        return getQueryResponse().getUPnPError();
    }

    public Service getService() {
        Node serviceNode = getServiceNode();
        if (serviceNode == null) {
            return null;
        }
        return new Service(this.mCastContext, serviceNode);
    }

    public String getValue() {
        return getStateVariableData().getValue();
    }

    public boolean hasAllowedValueList() {
        if (getAllowedValueList() != null) {
            return true;
        }
        return false;
    }

    public boolean hasAllowedValueRange() {
        if (getAllowedValueRange() != null) {
            return true;
        }
        return false;
    }

    public AllowedValueRange getAllowedValueRange() {
        Node node = getStateVariableNode().getNode("allowedValueRange");
        if (node == null) {
            return null;
        }
        return new AllowedValueRange(node);
    }

    public StateVariableData getStateVariableData() {
        Node stateVariableNode = getStateVariableNode();
        StateVariableData stateVariableData = (StateVariableData) stateVariableNode.getUserData();
        if (stateVariableData == null) {
            StateVariableData stateVariableData2 = new StateVariableData();
            stateVariableNode.setUserData(stateVariableData2);
            stateVariableData2.setNode(stateVariableNode);
            return stateVariableData2;
        }
        return stateVariableData;
    }

    public boolean isSendEvents() {
        String attributeValue = getStateVariableNode().getAttributeValue("sendEvents");
        if (attributeValue == null || !attributeValue.equalsIgnoreCase("yes")) {
            return false;
        }
        return true;
    }

    public AllowedValueList getAllowedValueList() {
        AllowedValueList allowedValueList = new AllowedValueList();
        Node node = getStateVariableNode().getNode("allowedValueList");
        if (node == null) {
            return null;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (AllowedValue.isAllowedValueNode(node2)) {
                allowedValueList.add(new AllowedValue(node2));
            }
        }
        return allowedValueList;
    }

    public boolean postQuerylAction() throws JSONException {
        QueryRequest queryRequest = new QueryRequest(this.mCastContext);
        queryRequest.setRequest(this);
        if (Debug.isOn()) {
            queryRequest.print();
        }
        QueryResponse queryResponsePost = queryRequest.post();
        if (Debug.isOn()) {
            queryResponsePost.print();
        }
        setQueryResponse(queryResponsePost);
        if (!queryResponsePost.isSuccessful()) {
            setValue(queryResponsePost.getReturnValue());
            return false;
        }
        setValue(queryResponsePost.getReturnValue());
        return true;
    }

    public void setServiceNode(Node node) {
        this.serviceNode = node;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    private void setQueryResponse(QueryResponse queryResponse) {
        getStateVariableData().setQueryResponse(queryResponse);
    }

    public void setQueryListener(QueryListener queryListener) {
        getStateVariableData().setQueryListener(queryListener);
    }

    public void setStatus(int i) {
        setStatus(i, UPnPStatus.code2String(i));
    }

    public void setValue(long j) throws JSONException {
        setValue(Long.toString(j));
    }

    public static boolean isStateVariableNode(Node node) {
        return "stateVariable".equals(node.getName());
    }

    public void setDataType(String str) {
        getStateVariableNode().setNode("dataType", str);
    }

    public void setDefaultValue(String str) {
        getStateVariableNode().setNode("defaultValue", str);
    }

    public void setName(String str) {
        getStateVariableNode().setNode("name", str);
    }

    public void setValue(int i) throws JSONException {
        setValue(Integer.toString(i));
    }

    public void set(StateVariable stateVariable) throws JSONException {
        setName(stateVariable.getName());
        setValue(stateVariable.getValue());
        setDataType(stateVariable.getDataType());
        setSendEvents(stateVariable.isSendEvents());
    }

    public void setAllowedValueRange(AllowedValueRange allowedValueRange) {
        getStateVariableNode().removeNode("allowedValueList");
        getStateVariableNode().removeNode("allowedValueRange");
        getStateVariableNode().addNode(allowedValueRange.getAllowedValueRangeNode());
    }

    public void setSendEvents(boolean z) {
        String str;
        Node stateVariableNode = getStateVariableNode();
        if (z) {
            str = "yes";
        } else {
            str = "no";
        }
        stateVariableNode.setAttribute("sendEvents", str);
    }

    public void setAllowedValueList(AllowedValueList allowedValueList) {
        getStateVariableNode().removeNode("allowedValueList");
        getStateVariableNode().removeNode("allowedValueRange");
        Node node = new Node("allowedValueList");
        Iterator it = allowedValueList.iterator();
        while (it.hasNext()) {
            node.addNode(((AllowedValue) it.next()).getAllowedValueNode());
        }
        getStateVariableNode().addNode(node);
    }

    public void setValue(String str) throws JSONException {
        String value = getStateVariableData().getValue();
        if (value != null && value.equals(str)) {
            return;
        }
        getStateVariableData().setValue(str);
        Service service = getService();
        if (service == null || !isSendEvents()) {
            return;
        }
        service.notify(this);
        this.mMonitor.sendEvent(str);
    }

    public StateVariable(ContextManager.CastContext castContext) {
        this.upnpStatus = new UPnPStatus();
        this.userData = null;
        this.serviceNode = null;
        this.stateVariableNode = new Node("stateVariable");
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
    }

    public boolean performQueryListener(QueryRequest queryRequest) throws JSONException {
        QueryListener queryListener = getQueryListener();
        if (queryListener == null) {
            return false;
        }
        QueryResponse queryResponse = new QueryResponse(this.mCastContext);
        StateVariable stateVariable = new StateVariable(this.mCastContext);
        stateVariable.set(this);
        stateVariable.setValue("");
        stateVariable.setStatus(404);
        if (queryListener.queryControlReceived(stateVariable)) {
            queryResponse.setResponse(stateVariable);
        } else {
            UPnPStatus status = stateVariable.getStatus();
            queryResponse.setFaultResponse(status.getCode(), status.getDescription());
        }
        queryRequest.post(queryResponse);
        return true;
    }

    public void setStatus(int i, String str) {
        this.upnpStatus.setCode(i);
        this.upnpStatus.setDescription(str);
    }

    public StateVariable(ContextManager.CastContext castContext, Node node, Node node2) {
        this.upnpStatus = new UPnPStatus();
        this.userData = null;
        this.serviceNode = node;
        this.stateVariableNode = node2;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
    }
}
