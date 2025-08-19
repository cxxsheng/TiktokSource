package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.ArgumentData;
import com.byted.cast.linkcommon.cybergarage.xml.Node;

/* loaded from: classes43.dex */
public class Argument {
    public Node argumentNode;
    public ContextManager.CastContext mCastContext;
    public Node serviceNode;
    public Object userData;

    private Node getServiceNode() {
        return this.serviceNode;
    }

    public Node getArgumentNode() {
        return this.argumentNode;
    }

    public Object getUserData() {
        return this.userData;
    }

    public boolean isOutDirection() {
        return !isInDirection();
    }

    public Action getAction() {
        return new Action(this.mCastContext, getServiceNode(), getActionNode());
    }

    public String getDirection() {
        return getArgumentNode().getNodeValue("direction");
    }

    public int getIntegerValue() {
        try {
            return Integer.parseInt(getValue());
        } catch (Exception unused) {
            return 0;
        }
    }

    public String getName() {
        return getArgumentNode().getNodeValue("name");
    }

    public String getRelatedStateVariableName() {
        return getArgumentNode().getNodeValue("relatedStateVariable");
    }

    public Service getService() {
        return new Service(this.mCastContext, getServiceNode());
    }

    public String getValue() {
        return getArgumentData().getValue();
    }

    public boolean isInDirection() {
        String direction = getDirection();
        if (direction == null) {
            return false;
        }
        return direction.equalsIgnoreCase("in");
    }

    private ArgumentData getArgumentData() {
        Node argumentNode = getArgumentNode();
        ArgumentData argumentData = (ArgumentData) argumentNode.getUserData();
        if (argumentData == null) {
            ArgumentData argumentData2 = new ArgumentData();
            argumentNode.setUserData(argumentData2);
            argumentData2.setNode(argumentNode);
            return argumentData2;
        }
        return argumentData;
    }

    public Node getActionNode() {
        Node parentNode;
        Node parentNode2 = getArgumentNode().getParentNode();
        if (parentNode2 == null || (parentNode = parentNode2.getParentNode()) == null || !Action.isActionNode(parentNode)) {
            return null;
        }
        return parentNode;
    }

    public StateVariable getRelatedStateVariable() {
        Service service = getService();
        if (service == null) {
            return null;
        }
        return service.getStateVariable(getRelatedStateVariableName());
    }

    public void setService(Service service) {
        service.getServiceNode();
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public void setValue(int i) {
        setValue(Integer.toString(i));
    }

    public static boolean isArgumentNode(Node node) {
        return "argument".equals(node.getName());
    }

    public void setDirection(String str) {
        getArgumentNode().setNode("direction", str);
    }

    public void setName(String str) {
        getArgumentNode().setNode("name", str);
    }

    public void setRelatedStateVariableName(String str) {
        getArgumentNode().setNode("relatedStateVariable", str);
    }

    public void setValue(String str) {
        getArgumentData().setValue(str);
    }

    public Argument(ContextManager.CastContext castContext) {
        this.argumentNode = new Node("argument");
        this.serviceNode = null;
        this.mCastContext = castContext;
    }

    public Argument(ContextManager.CastContext castContext, Node node) {
        this.argumentNode = new Node("argument");
        this.serviceNode = node;
        this.mCastContext = castContext;
    }

    public Argument(ContextManager.CastContext castContext, Node node, Node node2) {
        this.serviceNode = node;
        this.argumentNode = node2;
        this.mCastContext = castContext;
    }

    public Argument(ContextManager.CastContext castContext, String str, String str2) {
        this.mCastContext = castContext;
        this.argumentNode = new Node("argument");
        this.serviceNode = null;
        setName(str);
        setValue(str2);
    }
}
