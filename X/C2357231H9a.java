package X;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;

/* renamed from: X.1H9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357231H9a extends Scheduler {
    public static final C2357231H9a a = new C2357231H9a();

    @Override // rx.Scheduler
    public final C1HAL createWorker() {
        return new C1HAL() { // from class: X.1H9V
            public final C1H9X a = new C1H9X();

            @Override // X.InterfaceC2356081H4p
            public final boolean isUnsubscribed() {
                return this.a.isUnsubscribed();
            }

            @Override // X.InterfaceC2356081H4p
            public final void unsubscribe() {
                this.a.unsubscribe();
            }

            @Override // X.C1HAL
            public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
                c1h48.call();
                return C2357671HAs.LIZ;
            }

            @Override // X.C1HAL
            public final InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit) {
                new C2356091H4q(this.b.now() + timeUnit.toMillis(j), this, c1h48).call();
                return C2357671HAs.LIZ;
            }
        };
    }
}
