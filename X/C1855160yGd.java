package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855160yGd {
    public static C1855170yGe LIZ() {
        long jLIZLLL = C568800MCl.LIZLLL();
        if (C1855170yGe.LIZIZ == null || 0 != jLIZLLL) {
            synchronized (C1855170yGe.class) {
                if (C1855170yGe.LIZIZ == null || 0 != jLIZLLL) {
                    C1855170yGe.LIZIZ = new C1855170yGe(jLIZLLL);
                }
            }
        }
        C1855170yGe c1855170yGe = C1855170yGe.LIZIZ;
        Intrinsics.checkNotNull(c1855170yGe);
        return c1855170yGe;
    }
}
