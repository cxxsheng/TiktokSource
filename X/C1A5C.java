package X;

import Y.ARunnableS149S0200000_10;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.asynctask.NetworkAsyncTaskType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.1A5C, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5C {
    public static final ConcurrentHashMap<NetworkAsyncTaskType, C1A5C> LJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<C1A5D, ScheduledFuture> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<C1A5D, Runnable> LIZIZ = new ConcurrentHashMap<>();
    public final NetworkAsyncTaskType LIZJ;
    public final TransmitScheduledThreadPoolExecutor LIZLLL;

    public C1A5C(NetworkAsyncTaskType networkAsyncTaskType) {
        this.LIZJ = networkAsyncTaskType;
        final String strName = networkAsyncTaskType.name();
        this.LIZLLL = new TransmitScheduledThreadPoolExecutor(1, new ThreadFactory(strName) { // from class: X.0H2S
            public final String a;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new TransmitThread(new ARunnableS149S0200000_10(this, runnable, 10), this.a);
            }

            {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttnet-");
                sb.append(strName);
                this.a = StringBuilderCache.release(sb);
            }
        });
    }

    public static C1A5C LIZ(NetworkAsyncTaskType networkAsyncTaskType) {
        if (networkAsyncTaskType != null) {
            ConcurrentHashMap<NetworkAsyncTaskType, C1A5C> concurrentHashMap = LJ;
            if (concurrentHashMap.get(networkAsyncTaskType) == null) {
                synchronized (C1A5C.class) {
                    if (concurrentHashMap.get(networkAsyncTaskType) == null) {
                        concurrentHashMap.put(networkAsyncTaskType, new C1A5C(networkAsyncTaskType));
                    }
                }
            }
            return concurrentHashMap.get(networkAsyncTaskType);
        }
        throw new IllegalArgumentException("unsupported async task type");
    }

    public final void LIZIZ(final C1A5D c1a5d) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (c1a5d == null) {
            return;
        }
        c1a5d.setTaskType(this.LIZJ);
        try {
            Runnable runnable = new Runnable(c1a5d) { // from class: X.1A5B
                public CallbackRunnable _d_p;
                public final C1A5D a;

                @Override // java.lang.Runnable
                public final void run() {
                    C1A5C c1a5cLIZ;
                    try {
                        System.currentTimeMillis();
                        this.a.run();
                        Logger.debug();
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.asy19.NetworkAsyncTaskManager$InnerRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            if (!this.a.isLoop()) {
                                C1A5C.LIZ(this.a.getTaskType()).LIZIZ.remove(this.a);
                                c1a5cLIZ = C1A5C.LIZ(this.a.getTaskType());
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            if (!this.a.isLoop()) {
                                C1A5C.LIZ(this.a.getTaskType()).LIZIZ.remove(this.a);
                                C1A5C.LIZ(this.a.getTaskType()).LIZ.remove(this.a);
                            }
                            throw th2;
                        }
                    }
                    if (!this.a.isLoop()) {
                        C1A5C.LIZ(this.a.getTaskType()).LIZIZ.remove(this.a);
                        c1a5cLIZ = C1A5C.LIZ(this.a.getTaskType());
                        c1a5cLIZ.LIZ.remove(this.a);
                    }
                }

                {
                    this.a = c1a5d;
                }
            };
            if (c1a5d.isLoop()) {
                scheduledFutureSchedule = this.LIZLLL.scheduleWithFixedDelay(runnable, c1a5d.getInitialDelay(), c1a5d.getLoopInterval(), c1a5d.getTimeUnit());
            } else {
                scheduledFutureSchedule = this.LIZLLL.schedule(runnable, c1a5d.getInitialDelay(), c1a5d.getTimeUnit());
            }
            this.LIZIZ.put(c1a5d, runnable);
            this.LIZ.put(c1a5d, scheduledFutureSchedule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.asy19.NetworkAsyncTaskManager", "postTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
