package X;

import java.util.Arrays;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.exceptions.Exceptions;

/* renamed from: X.1H3S, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3S<T> implements Observable.OnSubscribe<T> {
    public final InterfaceC2355561H2p<? super T> a;
    public final Observable<T> b;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        Observable<T> observable = this.b;
        final InterfaceC2355561H2p<? super T> interfaceC2355561H2p = this.a;
        observable.unsafeSubscribe(new Subscriber<T>(subscriber, interfaceC2355561H2p) { // from class: X.1H2o
            public final Subscriber<? super T> a;
            public final InterfaceC2355561H2p<? super T> b;
            public boolean c;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (this.c) {
                    return;
                }
                try {
                    this.b.onCompleted();
                    this.c = true;
                    this.a.onCompleted();
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(T t2) throws Throwable {
                if (this.c) {
                    return;
                }
                try {
                    this.b.onNext(t2);
                    this.a.onNext(t2);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, this, t2);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) throws Throwable {
                if (this.c) {
                    C2356161H4x.LIZ(th);
                    return;
                }
                this.c = true;
                try {
                    this.b.onError(th);
                    this.a.onError(th);
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    this.a.onError(new CompositeException(Arrays.asList(th, th2)));
                }
            }

            {
                super(subscriber);
                this.a = subscriber;
                this.b = interfaceC2355561H2p;
            }
        });
    }

    public C1H3S(Observable<T> observable, InterfaceC2355561H2p<? super T> interfaceC2355561H2p) {
        this.b = observable;
        this.a = interfaceC2355561H2p;
    }
}
