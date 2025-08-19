package com.alipay.apmobilesecuritysdk.e;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public final class g {
    public static synchronized String a(Context context, String str) {
        String strA = com.alipay.sdk.m.b0.e.a(context, "openapi_file_pri", O.C("openApi", str), "");
        if (com.alipay.sdk.m.z.a.a(strA)) {
            return "";
        }
        String strB = com.alipay.sdk.m.y.c.b(com.alipay.sdk.m.y.c.a(), strA);
        return com.alipay.sdk.m.z.a.a(strB) ? "" : strB;
    }

    public static synchronized void a() {
    }

    public static synchronized void a(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            editorEdit.commit();
        }
    }

    public static synchronized void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "openapi_file_pri", 0).edit();
            if (editorEdit != null) {
                editorEdit.putString(O.C("openApi", str), com.alipay.sdk.m.y.c.a(com.alipay.sdk.m.y.c.a(), str2));
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }
}
