package X;

import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H7B, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H7B<T> implements InterfaceC2356021H4j<C20344014cF<T>, T> {
    public final Scheduler a;

    public C1H7B(Scheduler scheduler) {
        this.a = scheduler;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H7A
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                subscriber.onNext(new C20344014cF(this.b.a.now(), obj2));
            }
        };
    }
}
