package X;

import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H5M, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5M<T, U> implements InterfaceC2356021H4j<T, T> {
    public static final Object b = new Object();
    public final Observable<U> a;

    public C1H5M(Observable<U> observable) {
        this.a = observable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1H4p, X.1H5N, rx.Subscriber] */
    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H9I c1h9i = new C1H9I(subscriber, true);
        final AtomicReference atomicReference = new AtomicReference(b);
        final AtomicReference atomicReference2 = new AtomicReference();
        final ?? r2 = new Subscriber<Object>() { // from class: X.1H5N
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                onNext(null);
                c1h9i.onCompleted();
                ((InterfaceC2356081H4p) atomicReference2.get()).unsubscribe();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                AtomicReference atomicReference3 = atomicReference;
                Object obj3 = C1H5M.b;
                Object andSet = atomicReference3.getAndSet(obj3);
                if (andSet != obj3) {
                    c1h9i.onNext(andSet);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9i.onError(th);
                ((InterfaceC2356081H4p) atomicReference2.get()).unsubscribe();
            }
        };
        Subscriber<Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H5L
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                r2.onNext(null);
                c1h9i.onCompleted();
                r2.unsubscribe();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                atomicReference.set(obj2);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9i.onError(th);
                r2.unsubscribe();
            }
        };
        atomicReference2.lazySet(subscriber2);
        subscriber.add(subscriber2);
        subscriber.add(r2);
        this.a.unsafeSubscribe(r2);
        return subscriber2;
    }
}
