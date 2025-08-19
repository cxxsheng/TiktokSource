package X;

import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;

/* renamed from: X.1H5S, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5S<T> implements InterfaceC2356021H4j<T, T> {
    public final long a;
    public final Scheduler b;
    public final int c;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H5Q c1h5q = new C1H5Q(subscriber, this.c, this.a, this.b);
        subscriber.add(c1h5q);
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H5R
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                C1H5Q c1h5q2 = c1h5q;
                C2355771H3k.LJFF(c1h5q2.e, j, c1h5q2.f, c1h5q2.a, c1h5q2);
            }
        });
        return c1h5q;
    }

    public C1H5S(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.a = timeUnit.toMillis(j);
        this.b = scheduler;
        this.c = -1;
    }

    public C1H5S(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
        if (i >= 0) {
            this.a = timeUnit.toMillis(j);
            this.b = scheduler;
            this.c = i;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }
}
