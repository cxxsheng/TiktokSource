package X;

import rx.internal.schedulers.SchedulerWhen;

/* renamed from: X.1H8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2357081H8l implements InterfaceC2214731BfQ<SchedulerWhen.ScheduledAction, C1H53> {
    public final /* synthetic */ C1HAL a;

    public C2357081H8l(C1HAL c1hal) {
        this.a = c1hal;
    }

    @Override // X.InterfaceC2214731BfQ
    public final C1H53 call(SchedulerWhen.ScheduledAction scheduledAction) {
        final SchedulerWhen.ScheduledAction scheduledAction2 = scheduledAction;
        try {
            return new C1H53(new C1H55() { // from class: X.1H8z
                @Override // X.C1H4I
                public final void call(InterfaceC2356841H7n interfaceC2356841H7n) {
                    InterfaceC2356841H7n interfaceC2356841H7n2 = interfaceC2356841H7n;
                    interfaceC2356841H7n2.onSubscribe(scheduledAction2);
                    scheduledAction2.call(this.b.a, interfaceC2356841H7n2);
                }
            });
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C2356161H4x.LIZ(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
