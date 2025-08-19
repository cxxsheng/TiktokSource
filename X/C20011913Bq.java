package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.clientai.core.api.MLLogger;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20011913Bq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ScheduledExecutorService LIZLLL() {
        C20012513Bw c20012513Bw = C13C2.LIZ;
        if (c20012513Bw == null) {
            c20012513Bw = C20012713By.LIZ;
        }
        return c20012513Bw.LIZ();
    }

    @JvmStatic
    public static final void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ScheduledExecutorService scheduledExecutorServiceLIZLLL = LIZLLL();
        if (scheduledExecutorServiceLIZLLL != null) {
            scheduledExecutorServiceLIZLLL.execute(runnable);
        }
    }

    @JvmStatic
    public static final void LIZIZ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (j <= 0) {
            LIZ(runnable);
            return;
        }
        ScheduledExecutorService scheduledExecutorServiceLIZLLL = LIZLLL();
        if (scheduledExecutorServiceLIZLLL == null) {
            return;
        }
        scheduledExecutorServiceLIZLLL.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    public static void LIZJ(Runnable runnable, long j) {
        Future<?> futureSubmit;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ScheduledExecutorService scheduledExecutorServiceLIZLLL = LIZLLL();
        if (scheduledExecutorServiceLIZLLL != null && (futureSubmit = scheduledExecutorServiceLIZLLL.submit(runnable)) != null) {
            try {
                futureSubmit.get(j, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.cli2.co.api.MLTaskExecutor", "runSyncWithTimeout", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.cli2.co.api.MLTaskExecutor", "runSyncWithTimeout", "java/lang/Throwable", ProfileManager.VERSION);
                MLLogger.ILogger iLogger = C13C1.LIZ;
                if (iLogger == null) {
                    iLogger = C13C0.LIZ;
                }
                iLogger.customErrorReport("ml#task", "runSyncWithTimeout in error", th);
            }
        }
    }
}
