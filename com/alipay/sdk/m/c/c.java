package com.alipay.sdk.m.c;

import android.content.Context;
import com.alipay.sdk.m.r0.b;

/* loaded from: classes3.dex */
public class c implements com.alipay.sdk.m.b.b {
    public com.alipay.sdk.m.r0.b a;
    public boolean b = false;
    public boolean c = false;

    @Override // com.alipay.sdk.m.b.b
    public String a(Context context) {
        boolean z;
        if (context == null) {
            return null;
        }
        if (!this.b) {
            com.alipay.sdk.m.r0.b bVar = new com.alipay.sdk.m.r0.b();
            this.a = bVar;
            if (bVar.a(context, (b.InterfaceC0031b<String>) null) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
            this.b = true;
        }
        com.alipay.sdk.m.d.a.b("getOAID", "isSupported", Boolean.valueOf(this.c));
        if (!this.c || !this.a.e()) {
            return null;
        }
        return this.a.b();
    }
}
