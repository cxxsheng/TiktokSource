package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.11ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19569611ad {
    public TransmitThreadPoolExecutor LIZ;
    public TransmitThreadPoolExecutor LIZIZ;
    public TransmitScheduledThreadPoolExecutor LIZJ;
    public TransmitScheduledThreadPoolExecutor LIZLLL;
    public TransmitThreadPoolExecutor LJ;

    public final ScheduledExecutorService LIZ() {
        if (this.LIZLLL == null) {
            synchronized (C19569611ad.class) {
                if (this.LIZLLL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19550511Ue.class.getName());
                    sb.append("-CustomScheduledThreadPool");
                    this.LIZLLL = new TransmitScheduledThreadPoolExecutor(0, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.LIZLLL;
    }

    public final ScheduledExecutorService LIZIZ() {
        if (this.LIZJ == null) {
            synchronized (C19569611ad.class) {
                if (this.LIZJ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19550511Ue.class.getName());
                    sb.append("-ScheduledThreadPool");
                    this.LIZJ = new TransmitScheduledThreadPoolExecutor(0, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        return this.LIZJ;
    }

    public final void LJ(Runnable runnable, long j) {
        try {
            LIZIZ().schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.DownloadComponentManager", "submitScheduledTask", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZJ(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C11ZL.LJJIII()) {
            runnable.run();
            return;
        }
        if (this.LIZ == null) {
            synchronized (C19569611ad.class) {
                if (this.LIZ == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19550511Ue.class.getName());
                    sb.append("-CPUThreadPool");
                    this.LIZ = new TransmitThreadPoolExecutor(2, UserPublishActiveness.INVALID_VALUE, 30L, timeUnit, synchronousQueue, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        this.LIZ.execute(runnable);
    }

    public final void LIZLLL(Runnable runnable, boolean z) {
        if (runnable == null) {
            return;
        }
        if (z && !C11ZL.LJJIII()) {
            runnable.run();
            return;
        }
        if (this.LIZIZ == null) {
            synchronized (C19569611ad.class) {
                if (this.LIZIZ == null) {
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue = new SynchronousQueue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19550511Ue.class.getName());
                    sb.append("-IOThreadPool");
                    this.LIZIZ = new TransmitThreadPoolExecutor(5, UserPublishActiveness.INVALID_VALUE, 30L, timeUnit, synchronousQueue, new DefaultThreadFactory(StringBuilderCache.release(sb)));
                }
            }
        }
        this.LIZIZ.execute(runnable);
    }
}
