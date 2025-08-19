package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.soap.SOAP;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Argument;
import com.byted.cast.linkcommon.cybergarage.upnp.ArgumentList;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public class ActionRequest extends ControlRequest {
    public Node getActionNode() {
        Node bodyNode = getBodyNode();
        if (bodyNode == null || !bodyNode.hasNodes()) {
            return null;
        }
        return bodyNode.getNode(0);
    }

    public ActionResponse post() {
        SOAPResponse sOAPResponsePostMessage = postMessage(getRequestHost(), getRequestPort());
        ActionResponse actionResponse = new ActionResponse(this.mCastContext, sOAPResponsePostMessage);
        actionResponse.setCommandExecuteStatus(sOAPResponsePostMessage.getCommandExecuteStatus());
        return actionResponse;
    }

    public String getActionName() {
        String name;
        int iIndexOf;
        Node actionNode = getActionNode();
        if (actionNode == null || (name = actionNode.getName()) == null || (iIndexOf = name.indexOf(Constants.COLON_SEPARATOR) + 1) < 0) {
            return "";
        }
        return name.substring(iIndexOf, name.length());
    }

    public ArgumentList getArgumentList() {
        Node actionNode = getActionNode();
        int nNodes = actionNode.getNNodes();
        ArgumentList argumentList = new ArgumentList(this.mCastContext);
        for (int i = 0; i < nNodes; i++) {
            Argument argument = new Argument(this.mCastContext);
            Node node = actionNode.getNode(i);
            argument.setName(node.getName());
            argument.setValue(node.getValue());
            argumentList.add(argument);
        }
        return argumentList;
    }

    public ActionRequest(ContextManager.CastContext castContext) {
        super(castContext);
    }

    public ActionRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        super(castContext);
        set(hTTPRequest);
    }

    public ActionResponse retryPost(String str, int i) {
        SOAPResponse sOAPResponsePostMessage = postMessage(str, i);
        ActionResponse actionResponse = new ActionResponse(this.mCastContext, sOAPResponsePostMessage);
        actionResponse.setCommandExecuteStatus(sOAPResponsePostMessage.getCommandExecuteStatus());
        return actionResponse;
    }

    public void setRequest(Action action, ArgumentList argumentList) {
        Service service = action.getService();
        setRequestHost(service);
        setEnvelopeNode(SOAP.createEnvelopeBodyNode());
        Node envelopeNode = getEnvelopeNode();
        getBodyNode().addNode(createContentNode(service, action, argumentList));
        setContent(envelopeNode);
        String serviceType = service.getServiceType();
        String name = action.getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\"");
        sb.append(serviceType);
        sb.append("#");
        sb.append(name);
        sb.append("\"");
        setSOAPAction(StringBuilderCache.release(sb));
    }

    private Node createContentNode(Service service, Action action, ArgumentList argumentList) {
        String name = action.getName();
        String serviceType = service.getServiceType();
        Node node = new Node();
        node.setName("u", name);
        node.setNameSpace("u", serviceType);
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            Node node2 = new Node();
            node2.setName(argument.getName());
            node2.setValue(argument.getValue());
            node.addNode(node2);
        }
        return node;
    }
}
