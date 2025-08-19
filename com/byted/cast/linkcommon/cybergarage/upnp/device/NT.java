package com.byted.cast.linkcommon.cybergarage.upnp.device;

/* loaded from: classes43.dex */
public class NT {
    public static final boolean isRootDevice(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("upnp:rootdevice");
    }
}
