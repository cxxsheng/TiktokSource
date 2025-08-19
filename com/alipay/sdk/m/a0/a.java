package com.alipay.sdk.m.a0;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class a {
    public static a a = new a();

    public static a a() {
        return a;
    }

    public static String a(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
