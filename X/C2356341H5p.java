package X;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.functions.Func0;

/* renamed from: X.1H5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356341H5p<T, K, V> implements Observable.OnSubscribe<Map<K, Collection<V>>>, Func0<Map<K, Collection<V>>> {
    public final InterfaceC2214731BfQ<? super T, ? extends K> a;
    public final InterfaceC2214731BfQ<? super T, ? extends V> b;
    public final Func0<? extends Map<K, Collection<V>>> c;
    public final InterfaceC2214731BfQ<? super K, ? extends Collection<V>> d;
    public final Observable<T> e;

    @Override // rx.functions.Func0, java.util.concurrent.Callable
    public final Object call() {
        return new HashMap();
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) throws Throwable {
        final Subscriber subscriber = (Subscriber) obj;
        try {
            final Map<K, Collection<V>> mapCall = this.c.call();
            final InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ = this.a;
            final InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2 = this.b;
            final InterfaceC2214731BfQ<? super K, ? extends Collection<V>> interfaceC2214731BfQ3 = this.d;
            new C1H6W<T, Map<K, Collection<V>>>(subscriber, mapCall, interfaceC2214731BfQ, interfaceC2214731BfQ2, interfaceC2214731BfQ3) { // from class: X.1H65
                public final InterfaceC2214731BfQ<? super T, ? extends K> f;
                public final InterfaceC2214731BfQ<? super T, ? extends V> g;
                public final InterfaceC2214731BfQ<? super K, ? extends Collection<V>> h;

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
                        K kCall = this.f.call(t2);
                        V vCall = this.g.call(t2);
                        Collection<V> collectionCall = (Collection) ((Map) this.c).get(kCall);
                        if (collectionCall == null) {
                            collectionCall = this.h.call(kCall);
                            ((Map) this.c).put(kCall, collectionCall);
                        }
                        collectionCall.add(vCall);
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
                    this.h = interfaceC2214731BfQ3;
                }
            }.LIZIZ(this.e);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            subscriber.onError(th);
        }
    }

    public C2356341H5p(Observable<T> observable, InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2) {
        this(observable, interfaceC2214731BfQ, interfaceC2214731BfQ2, null, C2356511H6g.a);
    }

    public C2356341H5p(Observable<T> observable, InterfaceC2214731BfQ<? super T, ? extends K> interfaceC2214731BfQ, InterfaceC2214731BfQ<? super T, ? extends V> interfaceC2214731BfQ2, Func0<? extends Map<K, Collection<V>>> func0, InterfaceC2214731BfQ<? super K, ? extends Collection<V>> interfaceC2214731BfQ3) {
        this.e = observable;
        this.a = interfaceC2214731BfQ;
        this.b = interfaceC2214731BfQ2;
        if (func0 == null) {
            this.c = this;
        } else {
            this.c = func0;
        }
        this.d = interfaceC2214731BfQ3;
    }
}
