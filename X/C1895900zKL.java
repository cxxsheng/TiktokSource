package X;

import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;

/* renamed from: X.0zKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895900zKL {
    public static final double LIZ(ISlcExprEnv iSlcExprEnv) {
        Object service;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iSlcExprEnv != null) {
            service = iSlcExprEnv.getService();
        } else {
            service = null;
        }
        return (jCurrentTimeMillis - (C0DZ4.LJIIJ(0L, service) * 1000)) / 1000.0d;
    }
}
