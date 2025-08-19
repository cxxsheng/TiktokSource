package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.SoftReference;

/* renamed from: X.0wuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802810wuC {
    public static SoftReference<Handler> LIZ;
    public static SoftReference<Handler> LIZIZ;

    public static Handler LIZ() {
        Handler handler;
        SoftReference<Handler> softReference = LIZ;
        if (softReference != null && (handler = softReference.get()) != null) {
            return handler;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HunterThreadUtils_getMainThreadHandler_handler");
        LIZ = new SoftReference<>(transmitHandler);
        return transmitHandler;
    }

    public static void LIZIZ(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            LIZ().post(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[Catch: all -> 0x006e, TryCatch #0 {, blocks: (B:20:0x0048, B:22:0x004c, B:25:0x006a, B:24:0x0057), top: B:31:0x0048 }] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0wuA] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.Runnable r3) {
        /*
            X.0qdg r0 = X.C1561920qdf.LJI
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto Le
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            r0.scheduleDirect(r3)
            return
        Le:
            java.lang.ref.SoftReference<android.os.Handler> r0 = X.C1802810wuC.LIZIZ
            if (r0 == 0) goto L1e
            java.lang.Object r2 = r0.get()
            android.os.Handler r2 = (android.os.Handler) r2
            if (r2 == 0) goto L1e
        L1a:
            r2.post(r3)
            return
        L1e:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r2 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            X.0wuA r0 = X.C1802800wuB.LIZ
            if (r0 == 0) goto L45
            X.0wuA r0 = X.C1802800wuB.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.isAlive(r0)
            if (r0 == 0) goto L45
            X.0wuA r0 = X.C1802800wuB.LIZ
        L31:
            android.os.Looper r0 = r0.getLooper()
            r2.<init>(r0)
            java.lang.String r0 = "HunterThreadUtils_getAsyncThreadHandler_handler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r2, r0)
            java.lang.ref.SoftReference r0 = new java.lang.ref.SoftReference
            r0.<init>(r2)
            X.C1802810wuC.LIZIZ = r0
            goto L1a
        L45:
            java.lang.Class<X.0wuB> r1 = X.C1802800wuB.class
            monitor-enter(r1)
            X.0wuA r0 = X.C1802800wuB.LIZ     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L57
            X.0wuA r0 = X.C1802800wuB.LIZ     // Catch: java.lang.Throwable -> L6e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6e
            boolean r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.isAlive(r0)     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L6a
        L57:
            X.0wuA r0 = new X.0wuA     // Catch: java.lang.Throwable -> L6e
            r0.<init>()     // Catch: java.lang.Throwable -> L6e
            X.C1802800wuB.LIZ = r0     // Catch: java.lang.Throwable -> L6e
            r0 = 1
            android.os.Process.setThreadPriority(r0)     // Catch: java.lang.Throwable -> L6e
            X.0wuA r0 = X.C1802800wuB.LIZ     // Catch: java.lang.Throwable -> L6e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L6e
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r0)     // Catch: java.lang.Throwable -> L6e
        L6a:
            X.0wuA r0 = X.C1802800wuB.LIZ     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r1)
            goto L31
        L6e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1802810wuC.LIZJ(java.lang.Runnable):void");
    }
}
