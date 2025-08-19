package com.byted.cast.linkcommon.cybergarage.upnp.xml;

import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriberList;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.byted.cast.linkcommon.cybergarage.xml.Node;

/* loaded from: classes43.dex */
public class ServiceData extends NodeData {
    public ListenerList controlActionListenerList = new ListenerList();
    public Node scpdNode = null;
    public SubscriberList subscriberList = new SubscriberList();
    public String descriptionURL = "";
    public String sid = "";
    public long timeout = 0;

    public ListenerList getControlActionListenerList() {
        return this.controlActionListenerList;
    }

    public String getDescriptionURL() {
        return this.descriptionURL;
    }

    public Node getSCPDNode() {
        return this.scpdNode;
    }

    public String getSID() {
        return this.sid;
    }

    public SubscriberList getSubscriberList() {
        return this.subscriberList;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public void setDescriptionURL(String str) {
        this.descriptionURL = str;
    }

    public void setSCPDNode(Node node) {
        this.scpdNode = node;
    }

    public void setSID(String str) {
        this.sid = str;
    }

    public void setTimeout(long j) {
        this.timeout = j;
    }
}
