package com.byted.cast.linkcommon.cybergarage.upnp.device;

/* loaded from: classes43.dex */
public class USN {
    public static final boolean isRootDevice(String str) {
        if (str == null) {
            return false;
        }
        return str.endsWith("upnp:rootdevice");
    }

    public static final String getUDN(String str) {
        if (str == null) {
            return "";
        }
        int iIndexOf = str.indexOf("::");
        if (iIndexOf < 0) {
            return str.trim();
        }
        return new String(str.getBytes(), 0, iIndexOf).trim();
    }
}
