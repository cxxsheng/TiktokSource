package com.alipay.sdk.m.n0;

import android.content.Context;

/* loaded from: classes41.dex */
public class a {
    public static String c(Context context) {
        return a(context);
    }

    public static String d(Context context) {
        return b(context);
    }

    public static String a(Context context) {
        b bVarB = c.b(context);
        if (bVarB != null && !com.alipay.sdk.m.l0.f.m176a(bVarB.c())) {
            return bVarB.c();
        }
        return "ffffffffffffffffffffffff";
    }

    public static String b(Context context) {
        String strA = d.a(context).a();
        if (strA == null || com.alipay.sdk.m.l0.f.m176a(strA)) {
            return "ffffffffffffffffffffffff";
        }
        return strA;
    }
}
