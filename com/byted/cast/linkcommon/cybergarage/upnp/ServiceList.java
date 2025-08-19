package com.byted.cast.linkcommon.cybergarage.upnp;

import java.util.Vector;

/* loaded from: classes43.dex */
public class ServiceList extends Vector<Service> {
    public Service getService(int i) {
        try {
            return get(i);
        } catch (Exception unused) {
            return null;
        }
    }
}
