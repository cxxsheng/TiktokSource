package com.amap.api.col.s;

import android.content.Context;

/* loaded from: classes41.dex */
public class bx {
    public static bx a;
    public final Context b;
    public final String c = ce.a(bw.c("RYW1hcF9kZXZpY2VfYWRpdQ"));

    public final synchronized void a() {
        try {
            if (bo.c() == null) {
                bo.a(cb.a());
            }
        } catch (Throwable unused) {
        }
    }

    public bx(Context context) {
        this.b = context.getApplicationContext();
    }

    public final void a(String str) {
        by.a(this.b).a(this.c);
        by.a(this.b).b(str);
    }

    public static bx a(Context context) {
        if (a == null) {
            synchronized (bx.class) {
                if (a == null) {
                    a = new bx(context);
                }
            }
        }
        return a;
    }
}
