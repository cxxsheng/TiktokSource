package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* loaded from: classes41.dex */
public class fc {
    public static WeakReference<fa> a;

    public static void a(final Context context) {
        Cdo.d().submit(new Runnable() { // from class: com.amap.api.mapcore2d.fc.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (fc.class) {
                    fa faVarA = fh.a(fc.a);
                    fh.a(context, faVarA, dm.j, 50, 102400, "10");
                    if (faVarA.g == null) {
                        faVarA.g = new fl(new fk(context, new fp(), new de(new di(new dg())), "WImFwcG5hbWUiOiIlcyIsInBrZyI6IiVzIiwiZGl1IjoiJXMi", cq.b(context), cq.c(context), fc.c(context)));
                    }
                    faVarA.h = 14400000;
                    if (TextUtils.isEmpty(faVarA.i)) {
                        faVarA.i = "eKey";
                    }
                    if (faVarA.f == null) {
                        Context context2 = context;
                        faVarA.f = new ft(context2, faVarA.h, faVarA.i, new fq(5, faVarA.a, new fv(context2, false)));
                    }
                    fb.a(faVarA);
                }
            }
        });
    }

    public static String c(Context context) {
        String strV = cu.v(context);
        if (!TextUtils.isEmpty(strV)) {
            return strV;
        }
        String strH = cu.h(context);
        if (!TextUtils.isEmpty(strH)) {
            return strH;
        }
        String strM = cu.m(context);
        if (!TextUtils.isEmpty(strM)) {
            return strM;
        }
        return cu.b(context);
    }
}
