package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class fe {
    public static int a = 1000;
    public static boolean b = false;
    public static int c = 20;
    public static WeakReference<fa> d = null;
    public static int e = 10;

    public static void a(final Context context) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.fe.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    fa faVarA = fh.a(fe.d);
                    fh.a(context, faVarA, dm.i, fe.a, 2097152, "6");
                    faVarA.h = 14400000;
                    if (faVarA.g == null) {
                        faVarA.g = new fl(new fk(context, new fp(), new de(new dg(new di())), new String(dj.a(10)), cq.f(context), cu.v(context), cu.m(context), cu.h(context), cu.a(), Build.MANUFACTURER, Build.DEVICE, cu.x(context), cq.c(context), Build.MODEL, cq.d(context), cq.b(context)));
                    }
                    if (TextUtils.isEmpty(faVarA.i)) {
                        faVarA.i = "fKey";
                    }
                    Context context2 = context;
                    faVarA.f = new ft(context2, faVarA.h, faVarA.i, new fr(context2, fe.b, fe.e * 1024, fe.c * 1024));
                    fb.a(faVarA);
                } catch (Throwable th) {
                    Cdo.c(th, "ofm", "uold");
                }
            }
        });
    }

    public static synchronized void a(final fd fdVar, final Context context) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.fe.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (fe.class) {
                        String string = Long.toString(System.currentTimeMillis());
                        fa faVarA = fh.a(fe.d);
                        fh.a(context, faVarA, dm.i, fe.a, 2097152, "6");
                        if (faVarA.e == null) {
                            faVarA.e = new de(new dg(new di(new dg())));
                        }
                        fb.a(string, fdVar.a(), faVarA);
                    }
                } catch (Throwable th) {
                    Cdo.c(th, "ofm", "aple");
                }
            }
        });
    }
}
