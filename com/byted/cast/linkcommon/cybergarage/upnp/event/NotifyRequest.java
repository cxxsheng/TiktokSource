package com.byted.cast.linkcommon.cybergarage.upnp.event;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPRequest;
import com.byted.cast.linkcommon.cybergarage.xml.Node;

/* loaded from: classes43.dex */
public class NotifyRequest extends SOAPRequest {
    public int getEncrypt() {
        return getIntegerHeaderValue("ENCRYPT");
    }

    public int getPrivateService() {
        return getIntegerHeaderValue("PRIVATESERVICE");
    }

    public long getSEQ() {
        return getLongHeaderValue("SEQ");
    }

    public String getSID() {
        return Subscription.getSID(getHeaderValue("SID"));
    }

    private Node getVariableNode() {
        Node envelopeNode = getEnvelopeNode();
        if (envelopeNode == null || !envelopeNode.hasNodes()) {
            return null;
        }
        Node node = envelopeNode.getNode(0);
        if (!node.hasNodes()) {
            return null;
        }
        return node.getNode(0);
    }

    public PropertyList getPropertyList() {
        PropertyList propertyList = new PropertyList();
        Node envelopeNode = getEnvelopeNode();
        if (envelopeNode == null) {
            return propertyList;
        }
        for (int i = 0; i < envelopeNode.getNNodes(); i++) {
            Node node = envelopeNode.getNode(i);
            if (node != null) {
                propertyList.add(getProperty(node.getNode(0)));
            }
        }
        return propertyList;
    }

    public NotifyRequest(ContextManager.CastContext castContext) {
        super(castContext);
    }

    public void setEncrypt(int i) {
        setHeader("ENCRYPT", i);
    }

    public void setNT(String str) {
        setHeader("NT", str);
    }

    public void setNTS(String str) {
        setHeader("NTS", str);
    }

    public void setPrivateService(int i) {
        setHeader("PRIVATESERVICE", i);
    }

    public void setSEQ(long j) {
        setHeader("SEQ", Long.toString(j));
    }

    public void setSID(String str) {
        setHeader("SID", Subscription.toSIDHeaderString(str));
    }

    private Property getProperty(Node node) {
        Property property = new Property();
        if (node == null) {
            return property;
        }
        String name = node.getName();
        int iLastIndexOf = name.lastIndexOf(58);
        if (iLastIndexOf != -1) {
            name = name.substring(iLastIndexOf + 1);
        }
        property.setName(name);
        property.setValue(node.getValue());
        return property;
    }

    public NotifyRequest(ContextManager.CastContext castContext, HTTPRequest hTTPRequest) {
        super(castContext);
        set(hTTPRequest);
    }

    private Node createPropertySetNode(String str, String str2) {
        Node node = new Node("propertyset");
        node.setNameSpace("e", "urn:schemas-upnp-org:event-1-0");
        Node node2 = new Node("property");
        node.addNode(node2);
        Node node3 = new Node(str);
        node3.setValue(str2);
        node2.addNode(node3);
        return node;
    }

    public boolean setRequest(Subscriber subscriber, String str, String str2) {
        subscriber.getDeliveryURL();
        String sid = subscriber.getSID();
        long notifyCount = subscriber.getNotifyCount();
        String deliveryHost = subscriber.getDeliveryHost();
        String deliveryPath = subscriber.getDeliveryPath();
        int deliveryPort = subscriber.getDeliveryPort();
        setMethod("NOTIFY");
        setURI(deliveryPath);
        setHost(deliveryHost, deliveryPort);
        setNT("upnp:event");
        setNTS("upnp:propchange");
        setSID(sid);
        setSEQ(notifyCount);
        setContentType("text/xml; charset=\"utf-8\"");
        setContent(createPropertySetNode(str, str2));
        return true;
    }
}
