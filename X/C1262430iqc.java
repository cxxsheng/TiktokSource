package X;

import Y.ARunnableS36S0400000_27;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262430iqc {
    public static volatile C1262430iqc LIZJ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public volatile C1262440iqd LIZIZ;

    public static C1262430iqc LIZ() {
        if (LIZJ == null) {
            synchronized (C1262430iqc.class) {
                if (LIZJ == null) {
                    LIZJ = new C1262430iqc();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZIZ(C1267640iz1 c1267640iz1, C1260490inU c1260490inU) {
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate;
        ScheduledFuture<?> scheduledFuture;
        if (!this.LIZ.get()) {
            return;
        }
        C1262470iqg c1262470iqg = new C1262470iqg(c1267640iz1);
        c1262470iqg.LIZJ = c1260490inU;
        if (this.LIZIZ != null) {
            C1262440iqd c1262440iqd = this.LIZIZ;
            c1262440iqd.getClass();
            C1262460iqf c1262460iqf = (C1262460iqf) ((ConcurrentHashMap) c1262440iqd.LIZIZ).remove("thread_metrics");
            if (c1262460iqf != null && (scheduledFuture = c1262460iqf.LIZ) != null) {
                scheduledFuture.cancel(true);
            }
            ((ConcurrentHashMap) c1262440iqd.LIZJ).remove("thread_metrics");
            C1262460iqf c1262460iqf2 = new C1262460iqf(c1262470iqg);
            ((ConcurrentHashMap) c1262440iqd.LIZJ).put("thread_metrics", c1267640iz1);
            C1260490inU c1260490inU2 = c1262470iqg.LIZJ;
            if (c1260490inU2 != null) {
                ARunnableS36S0400000_27 aRunnableS36S0400000_27 = new ARunnableS36S0400000_27(c1262440iqd, c1262460iqf2.LIZIZ, c1262470iqg, c1267640iz1, 1);
                ScheduledExecutorService scheduledExecutorService = c1262440iqd.LIZ;
                if (scheduledExecutorService != null) {
                    scheduledFutureScheduleAtFixedRate = scheduledExecutorService.scheduleAtFixedRate(aRunnableS36S0400000_27, c1260490inU2.LIZIZ, c1260490inU2.LIZ, c1260490inU2.LIZJ);
                } else {
                    scheduledFutureScheduleAtFixedRate = null;
                }
                c1262460iqf2.LIZ = scheduledFutureScheduleAtFixedRate;
            }
            ((ConcurrentHashMap) c1262440iqd.LIZIZ).put("thread_metrics", c1262460iqf2);
        }
    }
}
