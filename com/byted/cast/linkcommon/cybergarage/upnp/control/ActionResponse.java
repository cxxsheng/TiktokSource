package com.byted.cast.linkcommon.cybergarage.upnp.control;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.Argument;
import com.byted.cast.linkcommon.cybergarage.upnp.ArgumentList;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes43.dex */
public class ActionResponse extends ControlResponse {
    private Node getActionResponseNode() {
        Node bodyNode = getBodyNode();
        if (bodyNode != null && bodyNode.hasNodes()) {
            return bodyNode.getNode(0);
        }
        return null;
    }

    public ArgumentList getResponse() {
        ArgumentList argumentList = new ArgumentList(this.mCastContext);
        Node actionResponseNode = getActionResponseNode();
        if (actionResponseNode == null) {
            return argumentList;
        }
        int nNodes = actionResponseNode.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node = actionResponseNode.getNode(i);
            argumentList.add(new Argument(this.mCastContext, node.getName(), node.getValue()));
        }
        return argumentList;
    }

    public ActionResponse(ContextManager.CastContext castContext) {
        super(castContext);
        setHeader("EXT", "");
        setHeader("Connection", "close");
    }

    public void setResponse(Action action) {
        setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        getBodyNode().addNode(createResponseNode(action));
        setContent(getEnvelopeNode());
    }

    private Node createResponseNode(Action action) {
        String name = action.getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("u:");
        sb.append(name);
        sb.append("Response");
        Node node = new Node(StringBuilderCache.release(sb));
        Service service = action.getService();
        if (service != null) {
            node.setAttribute("xmlns:u", service.getServiceType());
        }
        ArgumentList argumentList = action.getArgumentList();
        int size = argumentList.size();
        for (int i = 0; i < size; i++) {
            Argument argument = argumentList.getArgument(i);
            if (argument.isOutDirection()) {
                Node node2 = new Node();
                node2.setName(argument.getName());
                node2.setValue(argument.getValue());
                node.addNode(node2);
            }
        }
        return node;
    }

    public ActionResponse(ContextManager.CastContext castContext, SOAPResponse sOAPResponse) {
        super(castContext, sOAPResponse);
        setHeader("EXT", "");
        setHeader("Connection", "close");
    }
}
