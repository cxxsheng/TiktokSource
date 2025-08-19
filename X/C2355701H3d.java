package X;

import java.util.Iterator;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.OnSubscribeFromIterable;

/* renamed from: X.1H3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355701H3d<T, R> implements Observable.OnSubscribe<R> {
    public final T a;
    public final InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> b;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) throws Throwable {
        Subscriber subscriber = (Subscriber) obj;
        try {
            Iterator<? extends R> it = this.b.call(this.a).iterator();
            if (!it.hasNext()) {
                subscriber.onCompleted();
            } else {
                subscriber.setProducer(new OnSubscribeFromIterable.IterableProducer(subscriber, it));
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber, this.a);
        }
    }

    public C2355701H3d(T t2, InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ) {
        this.a = t2;
        this.b = interfaceC2214731BfQ;
    }
}
