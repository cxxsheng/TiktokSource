package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.soap.SOAP;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.cybergarage.upnp.StateVariable;
import com.byted.cast.linkcommon.cybergarage.xml.Node;

/* loaded from: classes43.dex */
public class QueryRequest extends ControlRequest {
    public String getVarName() {
        Node varNameNode = getVarNameNode();
        if (varNameNode == null) {
            return "";
        }
        return varNameNode.getValue();
    }

    public QueryResponse post() {
        return new QueryResponse(this.mCastContext, postMessage(getRequestHost(), getRequestPort()));
    }

    private Node getVarNameNode() {
        Node node;
        Node bodyNode = getBodyNode();
        if (bodyNode == null || !bodyNode.hasNodes() || (node = bodyNode.getNode(0)) == null || !node.hasNodes()) {
            return null;
        }
        return node.getNode(0);
    }

    public QueryRequest(ContextManager.CastContext castContext) {
        super(castContext);
    }

    private Node createContentNode(StateVariable stateVariable) {
        Node node = new Node();
        node.setName("u", "QueryStateVariable");
        node.setNameSpace("u", "urn:schemas-upnp-org:control-1-0");
        Node node2 = new Node();
        node2.setName("u", "varName");
        node2.setValue(stateVariable.getName());
        node.addNode(node2);
        return node;
    }

    public void setRequest(StateVariable stateVariable) {
        Service service = stateVariable.getService();
        service.getControlURL();
        setRequestHost(service);
        setEnvelopeNode(SOAP.createEnvelopeBodyNode());
        Node envelopeNode = getEnvelopeNode();
        getBodyNode().addNode(createContentNode(stateVariable));
        setContent(envelopeNode);
        setSOAPAction("urn:schemas-upnp-org:control-1-0#QueryStateVariable");
    }

    public QueryRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        super(castContext);
        set(hTTPRequest);
    }
}
