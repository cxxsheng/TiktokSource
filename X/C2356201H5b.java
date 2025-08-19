package X;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.Scheduler;
import rx.Subscriber;
import rx.exceptions.MissingBackpressureException;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356201H5b<T> extends Subscriber<T> implements C1H48 {
    public final Subscriber<? super T> a;
    public final C1HAL b;
    public final boolean c;
    public final Queue<Object> d;
    public final int e;
    public volatile boolean f;
    public final AtomicLong g = new AtomicLong();
    public final AtomicLong h = new AtomicLong();
    public Throwable i;
    public long j;

    public final void LIZIZ() {
        if (this.h.getAndIncrement() == 0) {
            this.b.LIZIZ(this);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (!isUnsubscribed() && !this.f) {
            this.f = true;
            LIZIZ();
        }
    }

    @Override // X.C1H48
    public final void call() {
        boolean z;
        long j = this.j;
        Queue<Object> queue = this.d;
        Subscriber<? super T> subscriber = this.a;
        long jAddAndGet = 1;
        do {
            long jLJI = this.g.get();
            while (true) {
                if (jLJI != j) {
                    boolean z2 = this.f;
                    Object objPoll = queue.poll();
                    if (objPoll == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (LIZ(z2, z, subscriber, queue)) {
                        return;
                    }
                    if (z) {
                        break;
                    }
                    if (objPoll == NotificationLite.LIZIZ) {
                        objPoll = null;
                    }
                    subscriber.onNext(objPoll);
                    j++;
                    if (j == this.e) {
                        jLJI = C2355771H3k.LJI(this.g, j);
                        request(j);
                        j = 0;
                    }
                } else if (LIZ(this.f, queue.isEmpty(), subscriber, queue)) {
                    return;
                }
            }
            this.j = j;
            jAddAndGet = this.h.addAndGet(-jAddAndGet);
        } while (jAddAndGet != 0);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (!isUnsubscribed() && !this.f) {
            this.i = th;
            this.f = true;
            LIZIZ();
            return;
        }
        C2356161H4x.LIZ(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (!isUnsubscribed() && !this.f) {
            Queue<Object> queue = this.d;
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            if (!queue.offer(t2)) {
                onError(new MissingBackpressureException());
            } else {
                LIZIZ();
            }
        }
    }

    public C2356201H5b(Scheduler scheduler, Subscriber<? super T> subscriber, boolean z, int i) {
        this.a = subscriber;
        this.b = scheduler.createWorker();
        this.c = z;
        i = i <= 0 ? C1H6A.c : i;
        this.e = i - (i >> 2);
        if (C2357711HAw.LIZIZ()) {
            this.d = new C1HB3(i);
        } else {
            this.d = new C1634330sWS(i);
        }
        request(i);
    }

    public final boolean LIZ(boolean z, boolean z2, Subscriber<? super T> subscriber, Queue<Object> queue) {
        if (subscriber.isUnsubscribed()) {
            queue.clear();
            return true;
        }
        if (z) {
            if (this.c) {
                if (z2) {
                    Throwable th = this.i;
                    try {
                        if (th != null) {
                            subscriber.onError(th);
                        } else {
                            subscriber.onCompleted();
                        }
                        return false;
                    } finally {
                    }
                }
                return false;
            }
            Throwable th2 = this.i;
            if (th2 != null) {
                queue.clear();
                try {
                    subscriber.onError(th2);
                    return true;
                } finally {
                }
            }
            if (z2) {
                try {
                    subscriber.onCompleted();
                    return true;
                } finally {
                }
            }
            return false;
        }
        return false;
    }
}
