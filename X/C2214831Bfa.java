package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214831Bfa {
    public static ExecutorService LIZ;

    public static ExecutorService LIZ() {
        if (LIZ == null) {
            LIZ = new TransmitThreadPoolExecutor(4, 8, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadPoolExecutor.DiscardPolicy());
        }
        ExecutorService executorService = LIZ;
        if (executorService == null) {
            Intrinsics.throwNpe();
        }
        return executorService;
    }

    public static void LIZIZ(final Runnable runnable) {
        LIZ().execute(new Runnable(runnable) { // from class: X.0qrj
            public CallbackRunnable _d_p;
            public final Runnable a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.a.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.exc8.mon38", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }

            {
                this.a = runnable;
            }
        });
    }
}
