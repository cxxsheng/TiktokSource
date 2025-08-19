package com.alipay.apmobilesecuritysdk.otherid;

import android.content.Context;
import com.alipay.sdk.m.b0.d;
import com.alipay.sdk.m.z.a;

/* loaded from: classes3.dex */
public class UmidSdkWrapper {
    public static volatile String cachedUmidToken = "";
    public static volatile boolean initUmidFinished;

    public static String compatUmidBug(Context context, String str) {
        if (!a.a(str) && !a.a(str, "000000000000000000000000")) {
            return str;
        }
        String utdid = UtdidWrapper.getUtdid(context);
        if (utdid != null && utdid.contains("?")) {
            utdid = "";
        }
        return !a.a(utdid) ? utdid : "";
    }

    public static synchronized String getSecurityToken(Context context) {
        return cachedUmidToken;
    }

    public static String startUmidTaskSync(Context context, int i) {
        return "";
    }

    public static synchronized void updateLocalUmidToken(Context context, String str) {
        if (a.b(str)) {
            d.a(context, "xxxwww_v2", "umidtk", str);
            cachedUmidToken = str;
        }
    }
}
