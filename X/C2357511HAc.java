package X;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import rx.internal.schedulers.ScheduledAction;

/* renamed from: X.1HAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357511HAc extends C1HAL implements C1H48 {
    public final C2357531HAe b;
    public final C2357641HAp c;
    public final C2356191H5a a = new C2356191H5a();
    public final AtomicBoolean d = new AtomicBoolean();

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.a.b;
    }

    @Override // X.C1H48
    public final void call() {
        C2357531HAe c2357531HAe = this.b;
        C2357641HAp c2357641HAp = this.c;
        c2357531HAe.getClass();
        c2357641HAp.i = System.nanoTime() + c2357531HAe.LIZIZ;
        c2357531HAe.LIZJ.offer(c2357641HAp);
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() throws Throwable {
        if (this.d.compareAndSet(false, true)) {
            this.c.LIZIZ(this);
        }
        this.a.unsubscribe();
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
        return LIZJ(c1h48, 0L, null);
    }

    public C2357511HAc(C2357531HAe c2357531HAe) {
        C2357641HAp c2357641HAp;
        this.b = c2357531HAe;
        if (!c2357531HAe.LIZLLL.b) {
            while (true) {
                if (!c2357531HAe.LIZJ.isEmpty()) {
                    c2357641HAp = c2357531HAe.LIZJ.poll();
                    if (c2357641HAp != null) {
                        break;
                    }
                } else {
                    c2357641HAp = new C2357641HAp(c2357531HAe.LIZ);
                    c2357531HAe.LIZLLL.LIZ(c2357641HAp);
                    break;
                }
            }
        } else {
            c2357641HAp = C2357541HAf.e;
        }
        this.c = c2357641HAp;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(final C1H48 c1h48, long j, TimeUnit timeUnit) {
        if (this.a.b) {
            return C2357671HAs.LIZ;
        }
        ScheduledAction scheduledActionLJI = this.c.LJI(new C1H48() { // from class: X.1HAm
            @Override // X.C1H48
            public final void call() {
                if (this.b.a.b) {
                    return;
                }
                c1h48.call();
            }
        }, j, timeUnit);
        this.a.LIZ(scheduledActionLJI);
        scheduledActionLJI.addParent(this.a);
        return scheduledActionLJI;
    }
}
