package com.amap.api.mapcore2d;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes41.dex */
public class fk extends fo {
    public Context a;
    public String b;
    public df e;
    public Object[] f;

    private String a(Context context) {
        try {
            return String.format(db.c(this.b), this.f);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Cdo.c(th, "ofm", "gpj");
            return "";
        }
    }

    private String b(Context context) {
        return db.a(this.e.b(db.a(a(context))));
    }

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) {
        String strA = db.a(bArr);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return db.a(O.C("{\"pinfo\":\"", b(this.a), "\",\"els\":[", strA, "]}"));
    }

    public fk(Context context, fo foVar, df dfVar, String str, Object... objArr) {
        super(foVar);
        this.a = context;
        this.b = str;
        this.e = dfVar;
        this.f = objArr;
    }
}
