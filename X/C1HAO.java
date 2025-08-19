package X;

import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1HAO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAO extends C1HAL implements InterfaceC2357701HAv {
    public final C1H9X a = new C1H9X();
    public final /* synthetic */ C1HAQ b;

    @Override // X.C1HAL
    public final long LIZ() {
        return this.b.now();
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.a.isUnsubscribed();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.a.unsubscribe();
    }

    public C1HAO(C1HAQ c1haq) {
        this.b = c1haq;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
        final C1HAR c1har = new C1HAR(0L, c1h48);
        ((PriorityQueue) this.b.a).add(c1har);
        return new C1H9X(new C1H48() { // from class: X.1HAV
            @Override // X.C1H48
            public final void call() {
                ((PriorityQueue) this.b.b.a).remove(c1har);
            }
        });
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit) {
        this.b.getClass();
        final C1HAR c1har = new C1HAR(timeUnit.toNanos(j) + 0, c1h48);
        ((PriorityQueue) this.b.a).add(c1har);
        return new C1H9X(new C1H48() { // from class: X.1HAU
            @Override // X.C1H48
            public final void call() {
                ((PriorityQueue) this.b.b.a).remove(c1har);
            }
        });
    }

    @Override // X.C1HAL
    public final void LIZLLL(C1H48 c1h48, long j, long j2, TimeUnit timeUnit) {
        C1HAM.LIZ(this, c1h48, j, j2, timeUnit, this);
    }
}
