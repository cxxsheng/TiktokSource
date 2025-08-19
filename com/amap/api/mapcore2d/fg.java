package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Random;

/* loaded from: classes41.dex */
public class fg {
    public static WeakReference<fa> a;

    public static void a(final Context context) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.fg.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    fa faVarA = fh.a(fg.a);
                    fh.a(context, faVarA, dm.h, 1000, 307200, "2");
                    if (faVarA.g == null) {
                        faVarA.g = new fi(new fm(context, new fj(new fn(new fp()))));
                    }
                    faVarA.h = 3600000;
                    if (TextUtils.isEmpty(faVarA.i)) {
                        faVarA.i = "cKey";
                    }
                    if (faVarA.f == null) {
                        Context context2 = context;
                        faVarA.f = new ft(context2, faVarA.h, faVarA.i, new fq(30, faVarA.a, new fv(context2, false)));
                    }
                    fb.a(faVarA);
                } catch (Throwable th) {
                    Cdo.c(th, "stm", "usd");
                }
            }
        });
    }

    public static synchronized void a(final ff ffVar, final Context context) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.fg.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (fg.class) {
                        fg.b(context, ffVar.a());
                    }
                } catch (Throwable th) {
                    Cdo.c(th, "stm", "as");
                }
            }
        });
    }

    public static void b(Context context, byte[] bArr) {
        fa faVarA = fh.a(a);
        fh.a(context, faVarA, dm.h, 1000, 307200, "2");
        if (faVarA.e == null) {
            faVarA.e = new dh();
        }
        Random random = new Random();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Integer.toString(random.nextInt(100)));
        sb.append(Long.toString(System.nanoTime()));
        try {
            fb.a(StringBuilderCache.release(sb), bArr, faVarA);
        } catch (Throwable th) {
            Cdo.c(th, "stm", "wts");
        }
    }
}
