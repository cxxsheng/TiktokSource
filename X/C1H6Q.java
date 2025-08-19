package X;

import java.util.Arrays;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H6Q, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6Q<T, R> implements Observable.OnSubscribe<R> {
    public final Observable<T> a;
    public final Observable<?>[] b;
    public final Iterable<Observable<?>> c;
    public final InterfaceC2271421Dof<R> d;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        int length;
        Subscriber subscriber = (Subscriber) obj;
        C1H9I c1h9i = new C1H9I(subscriber, true);
        Observable<?>[] observableArr = this.b;
        int i = 0;
        if (observableArr != null) {
            length = observableArr.length;
        } else {
            observableArr = new Observable[8];
            length = 0;
            for (Observable<?> observable : this.c) {
                if (length == observableArr.length) {
                    observableArr = (Observable[]) Arrays.copyOf(observableArr, (length >> 2) + length);
                }
                observableArr[length] = observable;
                length++;
            }
        }
        final C1H8Z c1h8z = new C1H8Z(subscriber, this.d, length);
        c1h9i.add(c1h8z);
        while (i < length) {
            if (!c1h9i.isUnsubscribed()) {
                final int i2 = i + 1;
                Subscriber<? super Object> subscriber2 = new Subscriber<Object>(c1h8z, i2) { // from class: X.1H8f
                    public final C1H8Z<?, ?> a;
                    public final int b;

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onCompleted() {
                        C1H8Z<?, ?> c1h8z2 = this.a;
                        if (c1h8z2.c.get(this.b) == C1H8Z.f) {
                            c1h8z2.onCompleted();
                        }
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onError(Throwable th) {
                        this.a.onError(th);
                    }

                    @Override // rx.Subscriber, X.InterfaceC2355561H2p
                    public final void onNext(Object obj2) {
                        C1H8Z<?, ?> c1h8z2 = this.a;
                        if (c1h8z2.c.getAndSet(this.b, obj2) == C1H8Z.f) {
                            c1h8z2.d.decrementAndGet();
                        }
                    }

                    {
                        this.a = c1h8z;
                        this.b = i2;
                    }
                };
                c1h8z.add(subscriber2);
                observableArr[i].unsafeSubscribe(subscriber2);
                i = i2;
            } else {
                return;
            }
        }
        this.a.unsafeSubscribe(c1h8z);
    }

    public C1H6Q(Observable<T> observable, Observable<?>[] observableArr, Iterable<Observable<?>> iterable, InterfaceC2271421Dof<R> interfaceC2271421Dof) {
        this.a = observable;
        this.b = observableArr;
        this.c = iterable;
        this.d = interfaceC2271421Dof;
    }
}
