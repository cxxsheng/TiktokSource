package com.amap.api.col.s;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public final class dj {
    public Context a;
    public bv b;
    public String c;

    public final byte[] a() {
        return bw.a(a(this.a, this.b, this.c));
    }

    public static String a(Context context, bv bvVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(bvVar.d());
            sb.append("\",\"product\":\"");
            sb.append(bvVar.b());
            sb.append("\",\"nt\":\"");
            sb.append(bo.d(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }
}
