package com.byted.cast.linkcommon.cybergarage.upnp.device;

import android.text.TextUtils;
import com.coremedia.iso.boxes.UserBox;

/* loaded from: classes43.dex */
public class ST {
    public static final boolean hasAvtransportService(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("urn:schemas-upnp-org:service:AVTransport");
    }

    public static final boolean isDIALDevice(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("urn:dial-multiscreen-org:service:dial:1");
    }

    public static final boolean isMediaRenderDevice(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("urn:schemas-upnp-org:device:MediaRenderer");
    }

    public static final boolean isAllDevice(String str) {
        if (str == null) {
            return false;
        }
        if (str.equals("ssdp:all")) {
            return true;
        }
        return str.equals("\"ssdp:all\"");
    }

    public static final boolean isRootDevice(String str) {
        if (str == null) {
            return false;
        }
        if (str.equals("upnp:rootdevice")) {
            return true;
        }
        return str.equals("\"upnp:rootdevice\"");
    }

    public static final boolean isURNDevice(String str) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("urn:schemas-upnp-org:device:")) {
            return true;
        }
        return str.startsWith("\"urn:schemas-upnp-org:device:");
    }

    public static final boolean isURNService(String str) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("urn:schemas-upnp-org:service:")) {
            return true;
        }
        return str.startsWith("\"urn:schemas-upnp-org:service:");
    }

    public static final boolean isUUIDDevice(String str) {
        if (str == null) {
            return false;
        }
        if (str.startsWith(UserBox.TYPE)) {
            return true;
        }
        return str.startsWith("\"uuid");
    }
}
