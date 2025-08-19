package X;

import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356241H5f<T, U> implements Observable.OnSubscribe<T> {
    public final Observable<? extends T> a;
    public final Func0<? extends Observable<U>> b;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        try {
            this.b.call().take(1).unsafeSubscribe(new Subscriber<Object>() { // from class: X.1H6J
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    Observable<? extends T> observable = this.b.a;
                    Subscriber subscriber2 = subscriber;
                    observable.unsafeSubscribe(new C2355891H3w(subscriber2, subscriber2));
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    subscriber.onError(th);
                }
            });
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }

    public C2356241H5f(Observable<? extends T> observable, Func0<? extends Observable<U>> func0) {
        this.a = observable;
        this.b = func0;
    }
}
