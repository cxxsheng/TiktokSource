package com.byted.cast.linkcommon.cybergarage.upnp.device;

/* loaded from: classes43.dex */
public class NTS {
    public static final boolean isAlive(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("ssdp:alive");
    }

    public static final boolean isByeBye(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("ssdp:byebye");
    }
}
