package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0bVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980340bVd {
    public static int LIZJ;
    public static TransmitThread LJ;
    public static RunnableC980330bVc LJFF;
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(true);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        if (r1 > r11.LIZJ()) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(long r9, X.C980350bVe r11, X.C980390bVi r12, kotlin.jvm.functions.Function2 r13, kotlin.jvm.functions.Function1 r14) {
        /*
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread r0 = X.C980340bVd.LJ
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L24
            boolean r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.isAlive(r0)
            if (r0 == 0) goto L24
        Lc:
            X.0bVc r2 = X.C980340bVd.LJFF
            if (r2 == 0) goto L23
            java.util.concurrent.CopyOnWriteArrayList<kotlin.Pair<kotlin.jvm.functions.Function2<com.ss.android.ugc.network.observer.NetworkState, java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.Object>>, kotlin.Unit>, kotlin.jvm.functions.Function1<java.util.HashMap<java.lang.String, java.lang.Object>, kotlin.Unit>>> r1 = r2.b
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r13, r14)
            r1.add(r0)
            java.util.concurrent.CopyOnWriteArrayList<java.lang.Long> r1 = r2.c
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            r1.add(r0)
        L23:
            return
        L24:
            long r7 = java.lang.System.currentTimeMillis()
            long r0 = X.C980340bVd.LIZ
            long r5 = r7 - r0
            int r0 = r11.LIZ()
            long r0 = (long) r0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 <= 0) goto L6a
            long r0 = X.C980340bVd.LIZIZ
            long r5 = r7 - r0
            r0 = 60000(0xea60, float:8.4078E-41)
            long r0 = (long) r0
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r4 <= 0) goto L5e
            X.C980340bVd.LIZIZ = r7
            X.C980340bVd.LIZJ = r2
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C980340bVd.LIZLLL
            r0.set(r2)
        L4a:
            X.0bVc r0 = new X.0bVc
            r0.<init>(r11, r12)
            X.C980340bVd.LJFF = r0
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread r1 = new com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread
            X.0bVc r0 = X.C980340bVd.LJFF
            r1.<init>(r0)
            X.C980340bVd.LJ = r1
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r1)
            goto Lc
        L5e:
            int r0 = X.C980340bVd.LIZJ
            int r1 = r0 + 1
            X.C980340bVd.LIZJ = r1
            int r0 = r11.LIZJ()
            if (r1 <= r0) goto L4a
        L6a:
            com.ss.android.ugc.network.observer.NetworkState r1 = com.ss.android.ugc.network.observer.NetworkState.UNKNOWN_STATUS
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r13.invoke(r1, r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C980340bVd.LIZLLL
            boolean r0 = r0.compareAndSet(r2, r3)
            if (r0 == 0) goto La6
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = r1.ordinal()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "network_status"
            r3.put(r0, r1)
            java.lang.String r0 = "1"
            java.util.HashMap r1 = X.C980380bVh.LIZ(r0, r12)
            java.lang.String r0 = "extra_info"
            r2.put(r0, r1)
            java.lang.String r0 = "network_status_detail"
            r3.put(r0, r2)
            r14.invoke(r3)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C980340bVd.LIZ(long, X.0bVe, X.0bVi, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):void");
    }
}
