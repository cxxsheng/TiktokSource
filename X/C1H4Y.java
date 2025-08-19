package X;

import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H4Y, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4Y<T> implements InterfaceC2356021H4j<T, T> {
    public final Scheduler a;

    public C1H4Y(Scheduler scheduler) {
        this.a = scheduler;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1H2x, java.lang.Object] */
    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        ?? r2 = new Subscriber<Object>() { // from class: X.1H2x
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
                subscriber.onNext(obj2);
            }
        };
        subscriber.add(new C1H9X(new C1H4Z(this, r2)));
        return r2;
    }
}
