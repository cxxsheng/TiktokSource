package X;

import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H5G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5G<T, U, R> implements InterfaceC2356021H4j<R, T> {
    public static final Object c = new Object();
    public final InterfaceC1358280lLD<? super T, ? super U, ? extends R> a;
    public final Observable<? extends U> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H9I c1h9i = new C1H9I(subscriber, false);
        subscriber.add(c1h9i);
        final AtomicReference atomicReference = new AtomicReference(c);
        Subscriber<Object> subscriber2 = new Subscriber<Object>(c1h9i) { // from class: X.1H5F
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                c1h9i.onCompleted();
                c1h9i.unsubscribe();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9i.onError(th);
                c1h9i.unsubscribe();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                Object obj3 = atomicReference.get();
                if (obj3 != C1H5G.c) {
                    try {
                        c1h9i.onNext(this.c.a.call(obj2, obj3));
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, this);
                    }
                }
            }
        };
        Subscriber<? super Object> subscriber3 = new Subscriber<Object>() { // from class: X.1H5H
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (atomicReference.get() == C1H5G.c) {
                    c1h9i.onCompleted();
                    c1h9i.unsubscribe();
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                atomicReference.set(obj2);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                c1h9i.onError(th);
                c1h9i.unsubscribe();
            }
        };
        c1h9i.add(subscriber2);
        c1h9i.add(subscriber3);
        this.b.unsafeSubscribe(subscriber3);
        return subscriber2;
    }

    public C1H5G(Observable<? extends U> observable, InterfaceC1358280lLD<? super T, ? super U, ? extends R> interfaceC1358280lLD) {
        this.b = observable;
        this.a = interfaceC1358280lLD;
    }
}
