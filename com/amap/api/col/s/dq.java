package com.amap.api.col.s;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public final class dq extends du {
    public Context a;
    public String b;
    public cs e;
    public Object[] f;

    private String b() {
        try {
            return String.format(bw.c(this.b), this.f);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            cl.c(th, "ofm", "gpj");
            return "";
        }
    }

    @Override // com.amap.api.col.s.du
    public final byte[] a(byte[] bArr) {
        String strA = bw.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return bw.a(O.C("{\"pinfo\":\"", bw.a(this.e.b(bw.a(b()))), "\",\"els\":[", strA, "]}"));
    }

    public dq(Context context, du duVar, cs csVar, String str, Object... objArr) {
        super(duVar);
        this.a = context;
        this.b = str;
        this.e = csVar;
        this.f = objArr;
    }
}
