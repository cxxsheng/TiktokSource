package X;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Subscriber;
import rx.exceptions.CompositeException;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H6C, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6C<T> extends Subscriber<Observable<? extends T>> {

    /* renamed from: m, reason: collision with root package name */
    public static final Throwable f4961m = new Throwable("Terminal error");
    public final Subscriber<? super T> a;
    public final boolean c;
    public boolean f;
    public boolean g;
    public long h;
    public InterfaceC2355971H4e i;
    public volatile boolean j;
    public Throwable k;
    public boolean l;
    public final C2357211H8y b = new C2357211H8y();
    public final AtomicLong d = new AtomicLong();
    public final C1634290sWO<Object> e = new C1634290sWO<>(C1H6A.c);

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.j = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        Throwable th;
        Throwable th2;
        synchronized (this) {
            if (this.f) {
                this.g = true;
                return;
            }
            this.f = true;
            boolean z = this.l;
            long j = this.h;
            Throwable th3 = this.k;
            if (th3 != null && th3 != (th2 = f4961m) && !this.c) {
                this.k = th2;
            }
            C1634290sWO<Object> c1634290sWO = this.e;
            AtomicLong atomicLong = this.d;
            Subscriber<? super T> subscriber = this.a;
            boolean z2 = this.j;
            while (true) {
                long j2 = 0;
                while (true) {
                    if (j2 != j) {
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        boolean zIsEmpty = c1634290sWO.isEmpty();
                        if (LIZ(z2, z, th3, c1634290sWO, subscriber, zIsEmpty)) {
                            return;
                        }
                        if (zIsEmpty) {
                            break;
                        }
                        C1H6E c1h6e = (C1H6E) c1634290sWO.poll();
                        Object objPoll = c1634290sWO.poll();
                        if (objPoll == NotificationLite.LIZIZ) {
                            objPoll = null;
                        }
                        if (atomicLong.get() == c1h6e.a) {
                            subscriber.onNext(objPoll);
                            j2++;
                        }
                    } else {
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        if (LIZ(this.j, z, th3, c1634290sWO, subscriber, c1634290sWO.isEmpty())) {
                            return;
                        }
                    }
                }
                synchronized (this) {
                    j = this.h;
                    if (j != Long.MAX_VALUE) {
                        j -= j2;
                        this.h = j;
                    }
                    if (!this.g) {
                        this.f = false;
                        return;
                    }
                    this.g = false;
                    z2 = this.j;
                    z = this.l;
                    th3 = this.k;
                    if (th3 != null && th3 != (th = f4961m) && !this.c) {
                        this.k = th;
                    }
                }
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        boolean zLIZJ;
        synchronized (this) {
            zLIZJ = LIZJ(th);
        }
        if (zLIZJ) {
            this.j = true;
            LIZIZ();
        } else {
            C2356161H4x.LIZ(th);
        }
    }

    public final boolean LIZJ(Throwable th) {
        Throwable th2 = this.k;
        if (th2 == f4961m) {
            return false;
        }
        if (th2 == null) {
            this.k = th;
            return true;
        }
        if (th2 instanceof CompositeException) {
            ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
            arrayList.add(th);
            this.k = new CompositeException(arrayList);
            return true;
        }
        this.k = new CompositeException(th2, th);
        return true;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(Object obj) {
        C1H6E c1h6e;
        Observable observable = (Observable) obj;
        long jIncrementAndGet = this.d.incrementAndGet();
        InterfaceC2356081H4p interfaceC2356081H4pCurrent = this.b.a.current();
        if (interfaceC2356081H4pCurrent != null) {
            interfaceC2356081H4pCurrent.unsubscribe();
        }
        synchronized (this) {
            c1h6e = new C1H6E(jIncrementAndGet, this);
            this.l = true;
            this.i = null;
        }
        this.b.LIZ(c1h6e);
        observable.unsafeSubscribe(c1h6e);
    }

    public C1H6C(Subscriber<? super T> subscriber, boolean z) {
        this.a = subscriber;
        this.c = z;
    }

    public final boolean LIZ(boolean z, boolean z2, Throwable th, C1634290sWO<Object> c1634290sWO, Subscriber<? super T> subscriber, boolean z3) {
        if (this.c) {
            if (z && !z2 && z3) {
                if (th != null) {
                    subscriber.onError(th);
                    return true;
                }
                subscriber.onCompleted();
                return true;
            }
            return false;
        }
        if (th != null) {
            c1634290sWO.clear();
            subscriber.onError(th);
            return true;
        }
        if (z && !z2 && z3) {
            subscriber.onCompleted();
            return true;
        }
        return false;
    }
}
