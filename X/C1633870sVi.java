package X;

import io.reactivex.Completable;
import io.reactivex.functions.Function;
import io.reactivex.internal.schedulers.SchedulerWhen;

/* renamed from: X.0sVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633870sVi implements Function<SchedulerWhen.ScheduledAction, Completable> {
    public final AbstractC1633840sVf a;

    public C1633870sVi(AbstractC1633840sVf abstractC1633840sVf) {
        this.a = abstractC1633840sVf;
    }

    @Override // io.reactivex.functions.Function
    public final Completable apply(SchedulerWhen.ScheduledAction scheduledAction) {
        final SchedulerWhen.ScheduledAction scheduledAction2 = scheduledAction;
        return new Completable(scheduledAction2) { // from class: X.0sVj
            public final SchedulerWhen.ScheduledAction a;

            @Override // io.reactivex.Completable
            public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
                interfaceC1629260sOH.onSubscribe(this.a);
                this.a.call(this.b.a, interfaceC1629260sOH);
            }

            {
                this.a = scheduledAction2;
            }
        };
    }
}
