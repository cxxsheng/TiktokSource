package X;

import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0sW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634060sW1 {
    public static final C1634050sW0 LIZ = new Scheduler() { // from class: X.0sW0
        public static final RxThreadFactory b = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
        public final ThreadFactory a = b;

        @Override // io.reactivex.Scheduler
        public final AbstractC1633840sVf createWorker() {
            return new C1633960sVr(this.a);
        }
    };
}
