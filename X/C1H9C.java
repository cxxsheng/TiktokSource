package X;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H9C, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9C<T> implements InterfaceC2356021H4j<T, T> {
    public final long a;
    public final TimeUnit b;
    public final Scheduler c;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.c.createWorker();
        subscriber.add(c1halCreateWorker);
        return new C1HA5(this, subscriber, c1halCreateWorker, subscriber);
    }

    public C1H9C(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = j;
        this.b = timeUnit;
        this.c = scheduler;
    }
}
