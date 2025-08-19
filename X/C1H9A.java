package X;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H9A, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9A<T> implements InterfaceC2356021H4j<T, T> {
    public final long a;
    public final TimeUnit b;
    public final Scheduler c;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.c.createWorker();
        C1H9I c1h9i = new C1H9I(subscriber, true);
        C2357211H8y c2357211H8y = new C2357211H8y();
        c1h9i.add(c1halCreateWorker);
        c1h9i.add(c2357211H8y);
        return new C2357471H9y(this, subscriber, c2357211H8y, c1halCreateWorker, c1h9i);
    }

    public C1H9A(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = j;
        this.b = timeUnit;
        this.c = scheduler;
    }
}
