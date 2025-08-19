package X;

import java.util.concurrent.TimeUnit;
import rx.Observable;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356431H5y<T> implements Observable.OnSubscribe<T> {
    public final Observable<? extends T> a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.d.createWorker();
        subscriber.add(c1halCreateWorker);
        c1halCreateWorker.LIZJ(new C1H48() { // from class: X.1H6n
            @Override // X.C1H48
            public final void call() {
                if (!subscriber.isUnsubscribed()) {
                    Observable<? extends T> observable = this.b.a;
                    Subscriber subscriber2 = subscriber;
                    observable.unsafeSubscribe(new C2355891H3w(subscriber2, subscriber2));
                }
            }
        }, this.b, this.c);
    }

    public C2356431H5y(long j, TimeUnit timeUnit, Observable observable, Scheduler scheduler) {
        this.a = observable;
        this.b = j;
        this.c = timeUnit;
        this.d = scheduler;
    }
}
