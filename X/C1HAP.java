package X;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HAP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAP extends C1HAL {
    public final AtomicInteger a = new AtomicInteger();
    public final PriorityBlockingQueue<C1HAS> b = new PriorityBlockingQueue<>();
    public final C1H9X c = new C1H9X();
    public final AtomicInteger d = new AtomicInteger();

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.c.isUnsubscribed();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.c.unsubscribe();
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
        return LJ(System.currentTimeMillis(), c1h48);
    }

    public final InterfaceC2356081H4p LJ(long j, C1H48 c1h48) {
        if (this.c.isUnsubscribed()) {
            return C2357671HAs.LIZ;
        }
        final C1HAS c1has = new C1HAS(c1h48, Long.valueOf(j), this.a.incrementAndGet());
        this.b.add(c1has);
        if (this.d.getAndIncrement() != 0) {
            return new C1H9X(new C1H48() { // from class: X.1HAq
                @Override // X.C1H48
                public final void call() {
                    this.b.b.remove(c1has);
                }
            });
        }
        do {
            C1HAS c1hasPoll = this.b.poll();
            if (c1hasPoll != null) {
                c1hasPoll.a.call();
            }
        } while (this.d.decrementAndGet() > 0);
        return C2357671HAs.LIZ;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit) {
        long jCurrentTimeMillis = System.currentTimeMillis() + timeUnit.toMillis(j);
        return LJ(jCurrentTimeMillis, new C2356091H4q(jCurrentTimeMillis, this, c1h48));
    }
}
