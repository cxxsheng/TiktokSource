package com.byted.cast.linkcommon.cybergarage.upnp.event;

import java.util.Vector;

/* loaded from: classes43.dex */
public class SubscriberList extends Vector {
    public Subscriber getSubscriber(int i) {
        Object obj;
        try {
            obj = get(i);
        } catch (Exception unused) {
            obj = null;
        }
        return (Subscriber) obj;
    }
}
