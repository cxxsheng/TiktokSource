package X;

import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H6E, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6E<T> extends Subscriber<T> {
    public final long a;
    public final C1H6C<T> b;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        C1H6C<T> c1h6c = this.b;
        long j = this.a;
        synchronized (c1h6c) {
            if (c1h6c.d.get() != j) {
                return;
            }
            c1h6c.l = false;
            c1h6c.i = null;
            c1h6c.LIZIZ();
        }
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        C1H6C<T> c1h6c = this.b;
        long j = this.a;
        synchronized (c1h6c) {
            if (c1h6c.d.get() != j) {
                return;
            }
            long j2 = c1h6c.h;
            c1h6c.i = interfaceC2355971H4e;
            interfaceC2355971H4e.request(j2);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        boolean zLIZJ;
        C1H6C<T> c1h6c = this.b;
        long j = this.a;
        synchronized (c1h6c) {
            if (c1h6c.d.get() == j) {
                zLIZJ = c1h6c.LIZJ(th);
                c1h6c.l = false;
                c1h6c.i = null;
            } else {
                zLIZJ = true;
            }
        }
        if (zLIZJ) {
            c1h6c.LIZIZ();
        } else {
            C2356161H4x.LIZ(th);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        C1H6C<T> c1h6c = this.b;
        synchronized (c1h6c) {
            if (c1h6c.d.get() != this.a) {
                return;
            }
            C1634290sWO<Object> c1634290sWO = c1h6c.e;
            if (t2 == null) {
                t2 = (T) NotificationLite.LIZIZ;
            }
            c1634290sWO.LIZ(this, t2);
            c1h6c.LIZIZ();
        }
    }

    public C1H6E(long j, C1H6C<T> c1h6c) {
        this.a = j;
        this.b = c1h6c;
    }
}
