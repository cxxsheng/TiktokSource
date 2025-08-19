package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1HA9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HA9<T> implements InterfaceC2356021H4j<List<T>, T> {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final int d;
    public final Scheduler e;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1HAL c1halCreateWorker = this.e.createWorker();
        C1H9I c1h9i = new C1H9I(subscriber, true);
        if (this.a == this.b) {
            final C1HAD c1had = new C1HAD(this, c1h9i, c1halCreateWorker);
            c1had.add(c1halCreateWorker);
            subscriber.add(c1had);
            C1HAL c1hal = c1had.b;
            C1H48 c1h48 = new C1H48() { // from class: X.1HAH
                @Override // X.C1H48
                public final void call() {
                    C1HAD c1had2 = c1had;
                    synchronized (c1had2) {
                        if (c1had2.d) {
                            return;
                        }
                        Collection collection = c1had2.c;
                        c1had2.c = new ArrayList();
                        try {
                            c1had2.a.onNext(collection);
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, c1had2);
                        }
                    }
                }
            };
            long j = this.a;
            c1hal.LIZLLL(c1h48, j, j, this.c);
            return c1had;
        }
        final C1HAA c1haa = new C1HAA(this, c1h9i, c1halCreateWorker);
        c1haa.add(c1halCreateWorker);
        subscriber.add(c1haa);
        c1haa.LIZ();
        C1HAL c1hal2 = c1haa.b;
        C1H48 c1h482 = new C1H48() { // from class: X.1HAK
            @Override // X.C1H48
            public final void call() {
                c1haa.LIZ();
            }
        };
        long j2 = this.b;
        c1hal2.LIZLLL(c1h482, j2, j2, this.c);
        return c1haa;
    }

    public C1HA9(long j, long j2, TimeUnit timeUnit, int i, Scheduler scheduler) {
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = i;
        this.e = scheduler;
    }
}
