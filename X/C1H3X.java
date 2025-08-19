package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H3X, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3X<T, TClosing> implements InterfaceC2356021H4j<List<T>, T> {
    public final Func0<? extends Observable<? extends TClosing>> a;
    public final int b;

    public C1H3X(Func0 func0) {
        this.a = func0;
        this.b = 16;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        try {
            Observable<? extends TClosing> observableCall = this.a.call();
            final C1H36 c1h36 = new C1H36(this, new C1H9I(subscriber, true));
            Subscriber<? super Object> subscriber2 = new Subscriber<Object>() { // from class: X.1H37
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    c1h36.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    c1h36.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    C1H36 c1h362 = c1h36;
                    synchronized (c1h362) {
                        if (c1h362.c) {
                            return;
                        }
                        Collection collection = c1h362.b;
                        c1h362.b = new ArrayList(c1h362.d.b);
                        try {
                            c1h362.a.onNext(collection);
                        } catch (Throwable th) {
                            c1h362.unsubscribe();
                            synchronized (c1h362) {
                                if (c1h362.c) {
                                    return;
                                }
                                c1h362.c = true;
                                Exceptions.throwOrReport(th, (InterfaceC2355561H2p<?>) c1h362.a);
                            }
                        }
                    }
                }
            };
            subscriber.add(subscriber2);
            subscriber.add(c1h36);
            observableCall.unsafeSubscribe(subscriber2);
            return c1h36;
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
            return new C1H33(C2355671H3a.LIZ);
        }
    }

    public C1H3X(final Observable<? extends TClosing> observable, int i) {
        this.a = new Func0<Observable<? extends TClosing>>() { // from class: X.1H3Z
            @Override // rx.functions.Func0, java.util.concurrent.Callable
            public final Object call() {
                return observable;
            }
        };
        this.b = i;
    }
}
