package X;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H99, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H99<T> implements InterfaceC2356021H4j<T, T> {
    public final long a;
    public final Scheduler b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H9B
            public long a = -1;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber
            public final void onStart() {
                request(Long.MAX_VALUE);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                long jNow = this.c.b.now();
                long j = this.a;
                if (j == -1 || jNow < j || jNow - j >= this.c.a) {
                    this.a = jNow;
                    subscriber.onNext(obj2);
                }
            }
        };
    }

    public C1H99(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = timeUnit.toMillis(j);
        this.b = scheduler;
    }
}
