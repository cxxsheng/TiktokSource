package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H8V, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8V {
    public static final C0H8V LIZ = new C0H8V();
    public static TransmitScheduledThreadPoolExecutor LIZIZ;

    public final ScheduledExecutorService LIZ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19808412Vj.class.getName());
                    sb.append("-ScheduledThreadPool");
                    final String strRelease = StringBuilderCache.release(sb);
                    LIZIZ = new TransmitScheduledThreadPoolExecutor(0, new ThreadFactory(strRelease) { // from class: X.0Gv2
                        public final String a;
                        public final AtomicInteger b;
                        public final boolean c;

                        {
                            Intrinsics.checkNotNullParameter(strRelease, "threadName");
                            this.a = strRelease;
                            this.b = new AtomicInteger();
                            this.c = false;
                        }

                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable) {
                            int iIncrementAndGet = this.b.incrementAndGet();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.a);
                            sb2.append('-');
                            sb2.append(iIncrementAndGet);
                            TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb2));
                            if (!this.c) {
                                if (transmitThread.isDaemon()) {
                                    transmitThread.setDaemon(false);
                                }
                                if (transmitThread.getPriority() != 5) {
                                    ThreadMethodProxy.setPriority(transmitThread, 5);
                                }
                            }
                            return transmitThread;
                        }
                    });
                }
            }
        }
        return LIZIZ;
    }

    public static void LIZIZ(Runnable runnable, long j) {
        try {
            ScheduledExecutorService scheduledExecutorServiceLIZ = LIZ.LIZ();
            if (scheduledExecutorServiceLIZ != null) {
                scheduledExecutorServiceLIZ.schedule(runnable, j, TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.ut.TimeDelayDetectionHelper", "submitScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
