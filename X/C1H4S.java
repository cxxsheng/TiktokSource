package X;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.producers.SingleProducer;

/* renamed from: X.1H4S, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4S<T> implements Observable.OnSubscribe<T> {
    public final Future<? extends T> a;
    public final long b;
    public final TimeUnit c;

    public C1H4S(Future<? extends T> future) {
        this.a = future;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        T t2;
        Subscriber subscriber = (Subscriber) obj;
        subscriber.add(new C1H9X(new C1H48() { // from class: X.1H4T
            @Override // X.C1H48
            public final void call() {
                this.a.a.cancel(true);
            }
        }));
        try {
            if (!subscriber.isUnsubscribed()) {
                TimeUnit timeUnit = this.c;
                if (timeUnit == null) {
                    t2 = this.a.get();
                } else {
                    t2 = this.a.get(this.b, timeUnit);
                }
                subscriber.setProducer(new SingleProducer(subscriber, t2));
            }
        } catch (Throwable th) {
            if (!subscriber.isUnsubscribed()) {
                Exceptions.throwOrReport(th, subscriber);
            }
        }
    }

    public C1H4S(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.a = future;
        this.b = j;
        this.c = timeUnit;
    }
}
