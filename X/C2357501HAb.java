package X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import rx.internal.schedulers.ScheduledAction;

/* renamed from: X.1HAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357501HAb extends C1HAL {
    public final C2356071H4o a;
    public final C2356191H5a b;
    public final C2356071H4o c;
    public final C2357661HAr d;

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.c.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.c.unsubscribe();
    }

    public C2357501HAb(C2357661HAr c2357661HAr) {
        C2356071H4o c2356071H4o = new C2356071H4o();
        this.a = c2356071H4o;
        C2356191H5a c2356191H5a = new C2356191H5a();
        this.b = c2356191H5a;
        this.c = new C2356071H4o(c2356071H4o, c2356191H5a);
        this.d = c2357661HAr;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(final C1H48 c1h48) {
        if (this.c.b) {
            return C2357671HAs.LIZ;
        }
        C2357661HAr c2357661HAr = this.d;
        C1H48 c1h482 = new C1H48() { // from class: X.1HAn
            @Override // X.C1H48
            public final void call() {
                if (this.b.c.b) {
                    return;
                }
                c1h48.call();
            }
        };
        C2356071H4o c2356071H4o = this.a;
        c2357661HAr.getClass();
        C2356161H4x.LIZJ(c1h482);
        ScheduledAction scheduledAction = new ScheduledAction(c1h482, c2356071H4o);
        c2356071H4o.LIZ(scheduledAction);
        scheduledAction.add(c2357661HAr.a.submit(scheduledAction));
        return scheduledAction;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(final C1H48 c1h48, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        if (this.c.b) {
            return C2357671HAs.LIZ;
        }
        C2357661HAr c2357661HAr = this.d;
        C1H48 c1h482 = new C1H48() { // from class: X.1HAo
            @Override // X.C1H48
            public final void call() {
                if (this.b.c.b) {
                    return;
                }
                c1h48.call();
            }
        };
        C2356191H5a c2356191H5a = this.b;
        c2357661HAr.getClass();
        C2356161H4x.LIZJ(c1h482);
        ScheduledAction scheduledAction = new ScheduledAction(c1h482, c2356191H5a);
        c2356191H5a.LIZ(scheduledAction);
        if (j <= 0) {
            futureSchedule = c2357661HAr.a.submit(scheduledAction);
        } else {
            futureSchedule = c2357661HAr.a.schedule(scheduledAction, j, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }
}
