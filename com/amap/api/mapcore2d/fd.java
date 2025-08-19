package com.amap.api.mapcore2d;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public class fd {
    public Context a;
    public da b;
    public String c;

    public byte[] a() {
        return db.a(a(this.a, this.b, this.c));
    }

    public fd(Context context, da daVar, String str) {
        this.a = context.getApplicationContext();
        this.b = daVar;
        this.c = str;
    }

    public static String a(Context context, da daVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(daVar.c());
            sb.append("\",\"product\":\"");
            sb.append(daVar.a());
            sb.append("\",\"nt\":\"");
            sb.append(cu.e(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sb.toString();
    }
}
