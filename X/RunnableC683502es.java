package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.JsonMemOptAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.02es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC683502es implements Runnable {
    public static final RunnableC683502es a = new RunnableC683502es();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C683202ep.LIZIZ();
        if ((JsonMemOptAB.LIZ() & 64) > 0) {
            try {
                Future<?> future = C683202ep.LIZLLL;
                if (future != null) {
                    future.cancel(true);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.jso.JsonMemHelper$trimMemoryWithRetry$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C683202ep.LIZLLL = ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.02er
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.02eq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C683202ep.LIZLLL = null;
                            C683202ep.LIZIZ();
                        }
                    });
                }
            }, 2L, TimeUnit.SECONDS);
        }
    }
}
