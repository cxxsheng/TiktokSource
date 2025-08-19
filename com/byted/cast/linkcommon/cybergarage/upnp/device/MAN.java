package com.byted.cast.linkcommon.cybergarage.upnp.device;

import android.text.TextUtils;

/* loaded from: classes42.dex */
public class MAN {
    public static final boolean isDiscover(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.equals("ssdp:discover")) {
            return true;
        }
        return str.equals("\"ssdp:discover\"");
    }
}
