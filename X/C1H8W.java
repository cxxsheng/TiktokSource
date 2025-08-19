package X;

import java.util.concurrent.TimeoutException;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H8W, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8W<T> extends Subscriber<T> {
    public final C2357211H8y a;
    public final C1H9I<T> b;
    public final InterfaceC2357151H8s<T> c;
    public final Observable<? extends T> d;
    public final C1HAL e;
    public final C2356591H6o f = new C2356591H6o();
    public boolean g;
    public long h;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        boolean z;
        synchronized (this) {
            if (!this.g) {
                z = true;
                this.g = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.a.unsubscribe();
            this.b.onCompleted();
        }
    }

    @Override // rx.Subscriber
    public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
        this.f.LIZJ(interfaceC2355971H4e);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        boolean z;
        synchronized (this) {
            if (!this.g) {
                z = true;
                this.g = true;
            } else {
                z = false;
            }
        }
        if (z) {
            this.a.unsubscribe();
            this.b.onError(th);
        }
    }

    public final void LIZ(long j) {
        boolean z;
        synchronized (this) {
            if (j == this.h && !this.g) {
                z = true;
                this.g = true;
            } else {
                z = false;
            }
        }
        if (z) {
            if (this.d == null) {
                this.b.onError(new TimeoutException());
                return;
            }
            Subscriber<T> subscriber = new Subscriber<T>() { // from class: X.1H8j
                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    this.a.b.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    this.a.b.onError(th);
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(T t2) {
                    this.a.b.onNext(t2);
                }

                @Override // rx.Subscriber
                public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                    this.a.f.LIZJ(interfaceC2355971H4e);
                }
            };
            this.d.unsafeSubscribe(subscriber);
            this.a.LIZ(subscriber);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        long j;
        boolean z;
        synchronized (this) {
            if (!this.g) {
                j = this.h + 1;
                this.h = j;
                z = true;
            } else {
                j = this.h;
                z = false;
            }
        }
        if (z) {
            this.b.onNext(t2);
            this.a.LIZ(this.c.LIZ(this, Long.valueOf(j), t2, this.e));
        }
    }

    public C1H8W(C1H9I<T> c1h9i, InterfaceC2357151H8s<T> interfaceC2357151H8s, C2357211H8y c2357211H8y, Observable<? extends T> observable, C1HAL c1hal) {
        this.b = c1h9i;
        this.c = interfaceC2357151H8s;
        this.a = c2357211H8y;
        this.d = observable;
        this.e = c1hal;
    }
}
