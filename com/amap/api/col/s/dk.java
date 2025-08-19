package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class dk {
    public static int a = 1000;
    public static boolean b = false;
    public static int c = 20;
    public static int d = 0;
    public static WeakReference<dh> e = null;
    public static int f = 10;

    public static class a extends ee {
        public CallbackRunnable _d_p;
        public int a = 2;
        public Context b;
        public dj c;

        @Override // com.amap.api.col.s.ee
        public final void a() {
            int i = this.a;
            if (i == 1) {
                try {
                    synchronized (dk.class) {
                        String string = Long.toString(System.currentTimeMillis());
                        dh dhVarA = dn.a(dk.e);
                        dn.a(this.b, dhVarA, cj.i, dk.a, 2097152, "6");
                        if (dhVarA.e == null) {
                            dhVarA.e = new cr(new ct(new cu(new ct())));
                        }
                        di.a(string, this.c.a(), dhVarA);
                    }
                    return;
                } catch (Throwable th) {
                    cl.c(th, "ofm", "aple");
                    return;
                }
            }
            if (i == 2) {
                try {
                    dh dhVarA2 = dn.a(dk.e);
                    dn.a(this.b, dhVarA2, cj.i, dk.a, 2097152, "6");
                    dhVarA2.h = 14400000;
                    if (dhVarA2.g == null) {
                        dhVarA2.g = new dr(new dq(this.b, new dv(), new cr(new ct(new cu())), new String(cf.a(10)), bk.f(this.b), bo.r(this.b), bo.k(this.b), bo.h(this.b), bo.a(), Build.MANUFACTURER, Build.DEVICE, bo.t(this.b), bk.c(this.b), Build.MODEL, bk.d(this.b), bk.b(this.b), bo.g(this.b), bo.a(this.b), String.valueOf(Build.VERSION.SDK_INT)));
                    }
                    if (TextUtils.isEmpty(dhVarA2.i)) {
                        dhVarA2.i = "fKey";
                    }
                    Context context = this.b;
                    dhVarA2.f = new dz(context, dhVarA2.h, dhVarA2.i, new dx(context, dk.b, dk.f * 1024, dk.c * 1024, "offLocKey", dk.d * 1024));
                    di.a(dhVarA2);
                } catch (Throwable th2) {
                    cl.c(th2, "ofm", "uold");
                }
            }
        }

        public a(Context context) {
            this.b = context;
        }
    }

    public static void a(Context context) {
        ed.a().b(new a(context));
    }
}
