package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.StateVariable;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes43.dex */
public class QueryResponse extends ControlResponse {
    public String getReturnValue() {
        Node returnNode = getReturnNode();
        if (returnNode == null) {
            return "";
        }
        return returnNode.getValue();
    }

    private Node getReturnNode() {
        Node node;
        Node bodyNode = getBodyNode();
        if (bodyNode == null || !bodyNode.hasNodes() || (node = bodyNode.getNode(0)) == null || !node.hasNodes()) {
            return null;
        }
        return node.getNode(0);
    }

    public QueryResponse(ContextManager.CastContext castContext) {
        super(castContext);
    }

    public void setResponse(StateVariable stateVariable) {
        String value = stateVariable.getValue();
        setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        getBodyNode().addNode(createResponseNode(value));
        setContent(getEnvelopeNode());
    }

    private Node createResponseNode(String str) {
        Node node = new Node();
        node.setName("u", "QueryStateVariableResponse");
        node.setNameSpace("u", "urn:schemas-upnp-org:control-1-0");
        Node node2 = new Node();
        node2.setName("return");
        node2.setValue(str);
        node.addNode(node2);
        return node;
    }

    public QueryResponse(ContextManager.CastContext castContext, SOAPResponse sOAPResponse) {
        super(castContext, sOAPResponse);
    }
}
