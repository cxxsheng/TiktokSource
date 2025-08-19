package com.alipay.sdk.m.c;

import android.content.Context;

/* loaded from: classes3.dex */
public class f implements com.alipay.sdk.m.b.b {
    public boolean a = false;

    @Override // com.alipay.sdk.m.b.b
    public String a(Context context) {
        if (context == null) {
            return null;
        }
        if (!this.a) {
            com.alipay.sdk.m.h0.a.e(context);
            this.a = true;
        }
        boolean zA = com.alipay.sdk.m.h0.a.a();
        com.alipay.sdk.m.d.a.b("getOAID", "isSupported", Boolean.valueOf(zA));
        if (!zA) {
            return null;
        }
        return com.alipay.sdk.m.h0.a.b(context);
    }
}
