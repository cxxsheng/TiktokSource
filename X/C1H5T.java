package X;

import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H5T, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5T<T> extends Subscriber<T> implements InterfaceC2214731BfQ<Object, T> {
    public final Subscriber<? super T> a;
    public final AtomicLong b = new AtomicLong();
    public final ArrayDeque<Object> c = new ArrayDeque<>();
    public final int d;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        C2355771H3k.LIZLLL(this.b, this.c, this.a, this);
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
        this.c.clear();
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (this.c.size() == this.d) {
            this.c.poll();
        }
        ArrayDeque<Object> arrayDeque = this.c;
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        arrayDeque.offer(t2);
    }

    public C1H5T(Subscriber<? super T> subscriber, int i) {
        this.a = subscriber;
        this.d = i;
    }
}
