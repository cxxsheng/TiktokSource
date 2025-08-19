package X;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.Scheduler;
import rx.internal.util.RxThreadFactory;

/* renamed from: X.1HAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357541HAf extends Scheduler implements InterfaceC2357691HAu {
    public static final long c;
    public static final TimeUnit d = TimeUnit.SECONDS;
    public static final C2357641HAp e;
    public static final C2357531HAe f;
    public final ThreadFactory a;
    public final AtomicReference<C2357531HAe> b = new AtomicReference<>(f);

    @Override // rx.Scheduler
    public final C1HAL createWorker() {
        return new C2357511HAc(this.b.get());
    }

    @Override // X.InterfaceC2357691HAu
    public final void shutdown() throws Throwable {
        while (true) {
            C2357531HAe c2357531HAe = this.b.get();
            C2357531HAe c2357531HAe2 = f;
            if (c2357531HAe == c2357531HAe2) {
                return;
            }
            AtomicReference<C2357531HAe> atomicReference = this.b;
            while (!atomicReference.compareAndSet(c2357531HAe, c2357531HAe2)) {
                if (atomicReference.get() != c2357531HAe) {
                    break;
                }
            }
            c2357531HAe.LIZ();
            return;
        }
    }

    @Override // X.InterfaceC2357691HAu
    public final void start() throws Throwable {
        C2357531HAe c2357531HAe = new C2357531HAe(c, this.a, d);
        AtomicReference<C2357531HAe> atomicReference = this.b;
        C2357531HAe c2357531HAe2 = f;
        while (!atomicReference.compareAndSet(c2357531HAe2, c2357531HAe)) {
            if (atomicReference.get() != c2357531HAe2) {
                c2357531HAe.LIZ();
                return;
            }
        }
    }

    static {
        C2357641HAp c2357641HAp = new C2357641HAp(RxThreadFactory.NONE);
        e = c2357641HAp;
        c2357641HAp.unsubscribe();
        C2357531HAe c2357531HAe = new C2357531HAe(0L, null, null);
        f = c2357531HAe;
        c2357531HAe.LIZ();
        c = Integer.getInteger("rx.io-scheduler.keepalive", 60).intValue();
    }

    public C2357541HAf(RxThreadFactory rxThreadFactory) throws Throwable {
        this.a = rxThreadFactory;
        start();
    }
}
