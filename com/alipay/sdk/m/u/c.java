package com.alipay.sdk.m.u;

import O.O;
import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;

/* loaded from: classes21.dex */
public class c {
    public static c b;

    public String b() {
        return "000000000000000";
    }

    public String c() {
        return "000000000000000";
    }

    public String d() {
        return "00:00:00:00:00:00";
    }

    public String a() {
        String strB = b();
        new StringBuilder();
        String strC = O.C(strB, "|");
        String strC2 = c();
        if (TextUtils.isEmpty(strC2)) {
            new StringBuilder();
            return O.C(strC, "000000000000000");
        }
        new StringBuilder();
        return O.C(strC, strC2);
    }

    public c(Context context) {
    }

    public static String a(Context context) {
        return b(context).a().substring(0, 8);
    }

    public static c b(Context context) {
        if (b == null) {
            b = new c(context);
        }
        return b;
    }

    public static String c(Context context) {
        if (context == null) {
            return "";
        }
        try {
            return context.getResources().getConfiguration().locale.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static g d(Context context) {
        try {
            NetworkInfo networkInfoA = com.alipay.sdk.m.w.b.a(null, context);
            if (networkInfoA != null) {
                if (networkInfoA.getType() == 0) {
                    return g.a(networkInfoA.getSubtype());
                }
                if (networkInfoA.getType() == 1) {
                    return g.WIFI;
                }
            }
            return g.NONE;
        } catch (Exception unused) {
            return g.NONE;
        }
    }
}
