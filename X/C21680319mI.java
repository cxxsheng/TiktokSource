package X;

import Y.ARunnableS381S0100000_45;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.19mI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21680319mI {
    public final ScheduledExecutorService LIZ;
    public final Runnable LIZIZ;
    public ScheduledFuture<?> LIZJ;

    public void LIZ() {
        ScheduledExecutorService scheduledExecutorService = this.LIZ;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.submit(new ARunnableS381S0100000_45(this, 2));
        }
    }

    public void LIZIZ(long j) {
        Runnable runnable;
        ScheduledFuture<?> scheduledFuture = this.LIZJ;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = null;
        this.LIZJ = null;
        if (j > 0 && j < Long.MAX_VALUE && (runnable = this.LIZIZ) != null) {
            ScheduledExecutorService scheduledExecutorService = this.LIZ;
            if (scheduledExecutorService != null) {
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorService.scheduleWithFixedDelay(runnable, 0L, j, TimeUnit.SECONDS);
            }
            this.LIZJ = scheduledFutureScheduleWithFixedDelay;
        }
    }

    public C21680319mI(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j) {
        this.LIZ = scheduledExecutorService;
        this.LIZIZ = runnable;
        LIZIZ(j);
    }
}
