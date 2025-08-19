package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0aLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935870aLu {
    public static final C935870aLu LIZ = new C935870aLu();
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static C03IB LJ;
    public static final List<C03IB> LJFF;

    static {
        C935920aLz c935920aLz = C935920aLz.LIZ;
        LIZIZ = c935920aLz.getValue().LJIILL();
        LIZJ = c935920aLz.getValue().LJIILJJIL();
        LIZLLL = c935920aLz.getValue().LIZIZ();
        LJFF = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0060 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            r9 = 0
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L48
            r7.<init>()     // Catch: java.lang.Throwable -> L48
            java.util.List<X.03IB> r0 = X.C935870aLu.LJFF     // Catch: java.lang.Throwable -> L48
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L48
            java.util.Iterator r8 = r0.iterator()     // Catch: java.lang.Throwable -> L48
            r5 = 0
        Lf:
            boolean r0 = r8.hasNext()     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L36
            java.lang.Object r6 = r8.next()     // Catch: java.lang.Throwable -> L46
            X.03IB r6 = (X.C03IB) r6     // Catch: java.lang.Throwable -> L46
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L46
            long r0 = r6.LIZLLL     // Catch: java.lang.Throwable -> L46
            long r3 = r3 - r0
            int r0 = X.C935870aLu.LIZJ     // Catch: java.lang.Throwable -> L46
            long r1 = (long) r0     // Catch: java.lang.Throwable -> L46
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L32
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L32
            int r5 = r5 + 1
            goto Lf
        L32:
            r7.add(r6)     // Catch: java.lang.Throwable -> L46
            goto Lf
        L36:
            java.util.List<X.03IB> r0 = X.C935870aLu.LJFF     // Catch: java.lang.Throwable -> L46
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L46
            boolean r0 = r0.removeAll(r7)     // Catch: java.lang.Throwable -> L46
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L46
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L46
            goto L5c
        L46:
            r4 = move-exception
            goto L4a
        L48:
            r4 = move-exception
            r5 = 0
        L4a:
            java.lang.String r3 = "c.b.a.li.n.pre11.str45"
            java.lang.String r2 = "chandustr31"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5c:
            int r0 = X.C935870aLu.LIZLLL
            if (r5 < r0) goto L61
            r9 = 1
        L61:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C935870aLu.LIZ():boolean");
    }
}
