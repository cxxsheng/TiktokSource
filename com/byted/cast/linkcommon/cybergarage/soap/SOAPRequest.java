package com.byted.cast.linkcommon.cybergarage.soap;

import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;

/* loaded from: classes43.dex */
public class SOAPRequest extends HTTPRequest {
    public Node rootNode;

    public Node getEnvelopeNode() {
        return getRootNode();
    }

    public String getSOAPAction() {
        return getStringHeaderValue("SOAPACTION");
    }

    public Node getBodyNode() {
        Node envelopeNode = getEnvelopeNode();
        if (envelopeNode == null || !envelopeNode.hasNodes()) {
            return null;
        }
        return envelopeNode.getNode(0);
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequest
    public void print() {
        Node rootNode;
        Debug.message(toString());
        if (hasContent() || (rootNode = getRootNode()) == null) {
            return;
        }
        Debug.message(rootNode.toString());
    }

    private synchronized Node getRootNode() {
        ByteArrayInputStream byteArrayInputStream;
        Parser xMLParser;
        Node node = this.rootNode;
        if (node != null) {
            return node;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(getContent());
            xMLParser = SOAP.getXMLParser();
        } catch (ParserException e) {
            Debug.warning(e);
        } catch (Exception e2) {
            Debug.warning(e2);
        }
        if (xMLParser != null) {
            this.rootNode = xMLParser.parse(byteArrayInputStream);
            return this.rootNode;
        }
        return this.rootNode;
    }

    private void setRootNode(Node node) {
        this.rootNode = node;
    }

    public void setEnvelopeNode(Node node) {
        setRootNode(node);
    }

    public void setSOAPAction(String str) {
        setStringHeader("SOAPACTION", str);
    }

    public SOAPRequest(ContextManager.CastContext castContext) {
        super(castContext);
        setContentType("text/xml; charset=\"utf-8\"");
        setMethod("POST");
    }

    public boolean isSOAPAction(String str) {
        String headerValue = getHeaderValue("SOAPACTION");
        if (headerValue == null) {
            return false;
        }
        if (headerValue.equals(str)) {
            return true;
        }
        String sOAPAction = getSOAPAction();
        if (sOAPAction == null) {
            return false;
        }
        return sOAPAction.equals(str);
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

    public SOAPRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        super(castContext);
        set(hTTPRequest);
    }

    public SOAPResponse postMessage(String str, int i) {
        HTTPResponse hTTPResponsePost = post(str, i);
        SOAPResponse sOAPResponse = new SOAPResponse(this.mCastContext, hTTPResponsePost);
        sOAPResponse.setCommandExecuteStatus(hTTPResponsePost.getCommandExecuteStatus());
        byte[] content = sOAPResponse.getContent();
        if (content.length <= 0) {
            return sOAPResponse;
        }
        try {
            sOAPResponse.setEnvelopeNode(SOAP.getXMLParser().parse(new ByteArrayInputStream(content)));
            return sOAPResponse;
        } catch (Exception e) {
            Debug.warning(e);
            CommandExecuteStatus commandExecuteStatus = new CommandExecuteStatus();
            if (e.getCause() != null) {
                commandExecuteStatus.setDescription(e.getCause().toString());
            } else {
                commandExecuteStatus.setDescription("http parse stream error");
            }
            commandExecuteStatus.setException(e.getLocalizedMessage());
            sOAPResponse.setCommandExecuteStatus(commandExecuteStatus);
            return sOAPResponse;
        }
    }
}
