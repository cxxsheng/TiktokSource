package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356381H5t<T, U> implements Observable.OnSubscribe<T> {
    public final Observable<? extends T> a;
    public final Observable<U> b;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C2357211H8y c2357211H8y = new C2357211H8y();
        subscriber.add(c2357211H8y);
        final C2355891H3w c2355891H3w = new C2355891H3w(subscriber, subscriber);
        Subscriber<? super U> subscriber2 = new Subscriber<Object>() { // from class: X.1H5v
            public boolean a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (this.a) {
                    return;
                }
                this.a = true;
                c2357211H8y.LIZ(C2357671HAs.LIZ);
                this.d.a.unsafeSubscribe(c2355891H3w);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (this.a) {
                    C2356161H4x.LIZ(th);
                } else {
                    this.a = true;
                    c2355891H3w.onError(th);
                }
            }
        };
        c2357211H8y.LIZ(subscriber2);
        this.b.unsafeSubscribe(subscriber2);
    }

    public C2356381H5t(Observable<? extends T> observable, Observable<U> observable2) {
        this.a = observable;
        this.b = observable2;
    }
}
