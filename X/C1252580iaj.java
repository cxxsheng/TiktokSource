package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0iaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252580iaj {
    public static volatile C1252560iah LIZ;

    public static C1252560iah LIZ() {
        if (LIZ == null && LIZ == null) {
            synchronized (C1252580iaj.class) {
                if (LIZ == null) {
                    LIZ = new C1252560iah();
                    ThreadMethodProxy.start(LIZ.LIZ);
                }
            }
        }
        return LIZ;
    }
}
