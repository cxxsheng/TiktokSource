package X;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import rx.Scheduler;

/* renamed from: X.1HAQ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAQ extends Scheduler {
    public static long b;
    public final Queue<C1HAR> a = new PriorityQueue(11, new Comparator<C1HAR>() { // from class: X.1HAT
        @Override // java.util.Comparator
        public final int compare(C1HAR c1har, C1HAR c1har2) {
            C1HAR c1har3 = c1har;
            C1HAR c1har4 = c1har2;
            long j = c1har3.LIZ;
            long j2 = c1har4.LIZ;
            if (j == j2) {
                long j3 = c1har3.LIZJ;
                long j4 = c1har4.LIZJ;
                if (j3 >= j4) {
                    if (j3 > j4) {
                        return 1;
                    }
                    return 0;
                }
                return -1;
            }
            if (j >= j2) {
                return 1;
            }
            return -1;
        }
    });

    @Override // rx.Scheduler
    public final C1HAL createWorker() {
        return new C1HAO(this);
    }

    @Override // rx.Scheduler
    public final long now() {
        return TimeUnit.NANOSECONDS.toMillis(0L);
    }
}
