package com.amap.api.mapcore2d;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class dy {
    public dt a;
    public Context b;

    public List<da> a() {
        try {
            return this.a.a(da.h(), da.class, true);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public void a(da daVar) {
        if (daVar == null) {
            return;
        }
        try {
            if (this.a == null) {
                this.a = a(this.b, false);
            }
            String strA = da.a(daVar.a());
            List<da> listB = this.a.b(strA, da.class);
            if (listB != null && listB.size() != 0) {
                if (a(listB, daVar)) {
                    this.a.a(strA, daVar);
                    return;
                }
                return;
            }
            this.a.a((dt) daVar);
        } catch (Throwable th) {
            Cdo.c(th, "sd", "it");
        }
    }

    public dy(Context context, boolean z) {
        this.b = context;
        this.a = a(context, z);
    }

    private boolean a(List<da> list, da daVar) {
        Iterator<da> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(daVar)) {
                return false;
            }
        }
        return true;
    }

    private dt a(Context context, boolean z) {
        try {
            return new dt(context, dt.a((Class<? extends ds>) dx.class));
        } catch (Throwable th) {
            if (!z) {
                Cdo.c(th, "sd", "gdb");
                return null;
            }
            return null;
        }
    }
}
