package com.byted.cast.linkcommon.cybergarage.soap;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class SOAPResponse extends HTTPResponse {
    public Node rootNode;

    private Node getRootNode() {
        return this.rootNode;
    }

    public Node getEnvelopeNode() {
        return getRootNode();
    }

    public Node getBodyNode() {
        Node envelopeNode = getEnvelopeNode();
        if (envelopeNode == null) {
            return null;
        }
        return envelopeNode.getNodeEndsWith("Body");
    }

    public String getFaultActor() {
        Node faultActorNode = getFaultActorNode();
        if (faultActorNode == null) {
            return "";
        }
        return faultActorNode.getValue();
    }

    public Node getFaultActorNode() {
        Node faultNode = getFaultNode();
        if (faultNode == null) {
            return null;
        }
        return faultNode.getNodeEndsWith("faultactor");
    }

    public String getFaultCode() {
        Node faultCodeNode = getFaultCodeNode();
        if (faultCodeNode == null) {
            return "";
        }
        return faultCodeNode.getValue();
    }

    public Node getFaultCodeNode() {
        Node faultNode = getFaultNode();
        if (faultNode == null) {
            return null;
        }
        return faultNode.getNodeEndsWith("faultcode");
    }

    public Node getFaultDetailNode() {
        Node faultNode = getFaultNode();
        if (faultNode == null) {
            return null;
        }
        return faultNode.getNodeEndsWith("detail");
    }

    public Node getFaultNode() {
        Node bodyNode = getBodyNode();
        if (bodyNode == null) {
            return null;
        }
        return bodyNode.getNodeEndsWith("Fault");
    }

    public String getFaultString() {
        Node faultStringNode = getFaultStringNode();
        if (faultStringNode == null) {
            return "";
        }
        return faultStringNode.getValue();
    }

    public Node getFaultStringNode() {
        Node faultNode = getFaultNode();
        if (faultNode == null) {
            return null;
        }
        return faultNode.getNodeEndsWith("faultstring");
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPResponse
    public void print() {
        Node rootNode;
        Debug.message(toString());
        if (hasContent() || (rootNode = getRootNode()) == null) {
            return;
        }
        Debug.message(rootNode.toString());
    }

    private void setRootNode(Node node) {
        this.rootNode = node;
    }

    public void setEnvelopeNode(Node node) {
        setRootNode(node);
    }

    public Node getMethodResponseNode(String str) {
        Node bodyNode = getBodyNode();
        if (bodyNode == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("Response");
        return bodyNode.getNodeEndsWith(StringBuilderCache.release(sb));
    }

    public SOAPResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setRootNode(SOAP.createEnvelopeBodyNode());
        setContentType("text/xml; charset=\"utf-8\"");
    }

    public void setContent(Node node) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(node.toString());
        setContent(StringBuilderCache.release(sb3));
    }

    public SOAPResponse(ContextManager.CastContext castContext, SOAPResponse sOAPResponse) {
        super(castContext, sOAPResponse);
        setEnvelopeNode(sOAPResponse.getEnvelopeNode());
        setContentType("text/xml; charset=\"utf-8\"");
    }

    public SOAPResponse(ContextManager.CastContext castContext, HTTPResponse hTTPResponse) {
        super(castContext, hTTPResponse);
        setRootNode(SOAP.createEnvelopeBodyNode());
        setContentType("text/xml; charset=\"utf-8\"");
    }
}
