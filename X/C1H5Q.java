package X;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import rx.Scheduler;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H5Q, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5Q<T> extends Subscriber<T> implements InterfaceC2214731BfQ<Object, T> {
    public final Subscriber<? super T> a;
    public final long b;
    public final Scheduler c;
    public final int d;
    public final AtomicLong e = new AtomicLong();
    public final ArrayDeque<Object> f = new ArrayDeque<>();
    public final ArrayDeque<Long> g = new ArrayDeque<>();

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        LIZ(this.c.now());
        this.g.clear();
        C2355771H3k.LIZLLL(this.e, this.f, this.a, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2214731BfQ
    public final T call(Object obj) {
        if (obj == NotificationLite.LIZIZ) {
            return null;
        }
        return obj;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.f.clear();
        this.g.clear();
        this.a.onError(th);
    }

    public final void LIZ(long j) {
        long j2 = j - this.b;
        while (true) {
            Long lPeek = this.g.peek();
            if (lPeek != null && lPeek.longValue() < j2) {
                this.f.poll();
                this.g.poll();
            } else {
                return;
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (this.d != 0) {
            long jNow = this.c.now();
            if (this.f.size() == this.d) {
                this.f.poll();
                this.g.poll();
            }
            LIZ(jNow);
            ArrayDeque<Object> arrayDeque = this.f;
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            arrayDeque.offer(t2);
            this.g.offer(Long.valueOf(jNow));
        }
    }

    public C1H5Q(Subscriber<? super T> subscriber, int i, long j, Scheduler scheduler) {
        this.a = subscriber;
        this.d = i;
        this.b = j;
        this.c = scheduler;
    }
}
