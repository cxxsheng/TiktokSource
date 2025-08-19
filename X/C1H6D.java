package X;

import java.util.Queue;
import rx.Subscriber;

/* renamed from: X.1H6D, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6D<T> extends Subscriber<T> {
    public static final int f = C1H6A.c / 4;
    public final C1H6B<T> a;
    public final long b;
    public volatile boolean c;
    public volatile C1H6A d;
    public int e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.c = true;
        this.a.LIZIZ();
    }

    @Override // rx.Subscriber
    public final void onStart() {
        int i = C1H6A.c;
        this.e = i;
        request(i);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.c = true;
        this.a.LJI().offer(th);
        this.a.LIZIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        long j;
        boolean z;
        Queue<Object> queue;
        C1H6B<T> c1h6b = this.a;
        if (c1h6b.d.get() != 0) {
            synchronized (c1h6b) {
                j = c1h6b.d.get();
                if (!c1h6b.i && j != 0) {
                    c1h6b.i = true;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                C1H6A c1h6a = this.d;
                if (c1h6a != null && (queue = c1h6a.a) != null && !queue.isEmpty()) {
                    C1H6B.LJIIIIZZ(this, t2);
                    c1h6b.LIZJ();
                    return;
                } else {
                    c1h6b.LJ(this, t2, j);
                    return;
                }
            }
        }
        C1H6B.LJIIIIZZ(this, t2);
        c1h6b.LIZIZ();
    }

    public C1H6D(C1H6B<T> c1h6b, long j) {
        this.a = c1h6b;
        this.b = j;
    }
}
