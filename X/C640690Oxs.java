package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0Oxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640690Oxs {
    public static PthreadHandlerThreadV2 LIZ;
    public static PthreadHandlerThreadV2 LIZIZ;
    public static TransmitHandler LIZJ;
    public static TransmitHandler LIZLLL;

    public static synchronized Handler LIZIZ() {
        return LIZLLL;
    }

    public static synchronized Handler LIZJ() {
        return LIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void LIZ() {
        /*
            java.lang.Class<X.0Oxs> r7 = X.C640690Oxs.class
            monitor-enter(r7)
            r6 = 0
            X.C640690Oxs.LIZJ = r6     // Catch: java.lang.Throwable -> L3c
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2 r5 = X.C640690Oxs.LIZ     // Catch: java.lang.Throwable -> L3c
            X.C640690Oxs.LIZ = r6     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L1f
            r5.quitSafely()     // Catch: java.lang.Throwable -> L10
            goto L1f
        L10:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.liv6.ut.InteractThreadUtils"
            java.lang.String r2 = "destroyThread"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3c
            r5.quit()     // Catch: java.lang.Throwable -> L3c
        L1f:
            X.C640690Oxs.LIZLLL = r6     // Catch: java.lang.Throwable -> L3c
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2 r5 = X.C640690Oxs.LIZIZ     // Catch: java.lang.Throwable -> L3c
            X.C640690Oxs.LIZIZ = r6     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L3a
            r5.quitSafely()     // Catch: java.lang.Throwable -> L2b
            goto L3a
        L2b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.liv6.ut.InteractThreadUtils"
            java.lang.String r2 = "destroyThread"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3c
            r5.quit()     // Catch: java.lang.Throwable -> L3c
        L3a:
            monitor-exit(r7)
            return
        L3c:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C640690Oxs.LIZ():void");
    }

    public static synchronized void LJ(Runnable runnable) {
        TransmitHandler transmitHandler = LIZLLL;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }

    public static synchronized void LJFF(Runnable runnable) {
        TransmitHandler transmitHandler = LIZJ;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }

    public static synchronized void LIZLLL(long j, Runnable runnable) {
        TransmitHandler transmitHandler = LIZLLL;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(runnable, j);
        }
    }
}
