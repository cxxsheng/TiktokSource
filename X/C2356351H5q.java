package X;

import java.util.HashMap;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356351H5q<T, K, V> implements Observable.OnSubscribe<Map<K, V>>, Func0<Map<K, V>> {
    public final Observable<T> a;
    public final InterfaceC2214731BfQ<? super T, ? extends K> b;
    public final InterfaceC2214731BfQ<? super T, ? extends V> c;
    public final Func0<? extends Map<K, V>> d;

    @Override // rx.functions.Func0, java.util.concurrent.Callable
    public final Object call() {
        return new HashMap();
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        try {
            final Map<K, V> mapCall = this.d.call();
            final InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ = this.b;
            final InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2 = this.c;
            new C1H6W<T, Map<K, V>>(subscriber, mapCall, interfaceC2214731BfQ, interfaceC2214731BfQ2) { // from class: X.1H66
                public final InterfaceC2214731BfQ<? super T, ? extends K> f;
                public final InterfaceC2214731BfQ<? super T, ? extends V> g;

                @Override // rx.Subscriber
                public final void onStart() {
                    request(Long.MAX_VALUE);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T t2) throws Throwable {
                    if (this.e) {
                        return;
                    }
                    try {
                        ((Map) this.c).put(this.f.call(t2), this.g.call(t2));
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        unsubscribe();
                        onError(th);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.c = mapCall;
                    this.b = true;
                    this.f = interfaceC2214731BfQ;
                    this.g = interfaceC2214731BfQ2;
                }
            }.LIZIZ(this.a);
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
        }
    }

    public C2356351H5q(Observable<T> observable, InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2, Func0<? extends Map<K, V>> func0) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
        this.c = interfaceC2214731BfQ2;
        if (func0 == null) {
            this.d = this;
        } else {
            this.d = func0;
        }
    }
}
