package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H8R, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8R<T, U> implements InterfaceC2356021H4j<Observable<T>, T> {
    public static final Object b = new Object();
    public final Observable<U> a;

    public C1H8R(Observable<U> observable) {
        this.a = observable;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H8J c1h8j = new C1H8J(subscriber);
        Subscriber<U> subscriber2 = new Subscriber<U>(c1h8j) { // from class: X.1H8T
            public final C1H8J<T> a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                this.a.onCompleted();
            }

            @Override // rx.Subscriber
            public final void onStart() {
                request(Long.MAX_VALUE);
            }

            {
                this.a = c1h8j;
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(U u) {
                this.a.LIZJ();
            }
        };
        subscriber.add(c1h8j);
        subscriber.add(subscriber2);
        c1h8j.LIZJ();
        this.a.unsafeSubscribe(subscriber2);
        return c1h8j;
    }
}
