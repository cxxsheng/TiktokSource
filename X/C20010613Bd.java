package X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.13Bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20010613Bd {
    public static ExecutorService LIZ;
    public static ScheduledExecutorService LIZIZ;

    public static ScheduledExecutorService LIZ() {
        ScheduledExecutorService scheduledExecutorService = LIZIZ;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        if (C20011713Bo.LIZIZ != null) {
            synchronized (C20010613Bd.class) {
                if (LIZIZ == null) {
                    ScheduledExecutorService scheduledExecutorServiceLIZIZ = C20011713Bo.LIZIZ.LIZIZ();
                    LIZIZ = scheduledExecutorServiceLIZIZ;
                    if (scheduledExecutorServiceLIZIZ == null) {
                        LIZIZ = C20010413Bb.LIZ();
                    }
                }
            }
            return LIZIZ;
        }
        return C20010413Bb.LIZ();
    }

    public static void LIZIZ(Runnable runnable) {
        LIZ().execute(runnable);
    }

    public static void LIZJ(long j, Runnable runnable) {
        if (j <= 0) {
            LIZIZ(runnable);
        } else {
            LIZ().schedule(runnable, j, TimeUnit.MILLISECONDS);
        }
    }
}
