package X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357421H9t<T> implements Observable.OnSubscribe<T> {
    public final C1H7D<? extends T> a;
    public volatile C2356191H5a b = new C2356191H5a();
    public final AtomicInteger c = new AtomicInteger(0);
    public final ReentrantLock d = new ReentrantLock();

    public C2357421H9t(C1H7D<? extends T> c1h7d) {
        this.a = c1h7d;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        boolean z;
        final Subscriber subscriber = (Subscriber) obj;
        this.d.lock();
        if (this.c.incrementAndGet() == 1) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.a.LIZ(new C1H4I<InterfaceC2356081H4p>() { // from class: X.1H9u
                    @Override // X.C1H4I
                    public final void call(InterfaceC2356081H4p interfaceC2356081H4p) {
                        try {
                            this.c.b.LIZ(interfaceC2356081H4p);
                            C2357421H9t c2357421H9t = this.c;
                            Subscriber subscriber2 = subscriber;
                            C2356191H5a c2356191H5a = c2357421H9t.b;
                            subscriber2.add(new C1H9X(new C1HA0(c2357421H9t, c2356191H5a)));
                            c2357421H9t.a.unsafeSubscribe(new C2357441H9v(c2357421H9t, subscriber2, subscriber2, c2356191H5a));
                        } finally {
                            this.c.d.unlock();
                            atomicBoolean.set(false);
                        }
                    }
                });
                if (z) {
                    return;
                } else {
                    return;
                }
            } finally {
                if (atomicBoolean.get()) {
                }
            }
        }
        try {
            C2356191H5a c2356191H5a = this.b;
            subscriber.add(new C1H9X(new C1HA0(this, c2356191H5a)));
            this.a.unsafeSubscribe(new C2357441H9v(this, subscriber, subscriber, c2356191H5a));
        } finally {
            this.d.unlock();
        }
    }
}
