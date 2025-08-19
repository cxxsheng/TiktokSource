package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633060sUP<T> extends AbstractC1633080sUR<T> implements InterfaceC1633090sUS<Object> {
    public final AbstractC1633080sUR<T> a;
    public boolean b;
    public C1633050sUO<Object> c;
    public volatile boolean d;

    @Override // X.AbstractC1633080sUR
    public final Throwable getThrowable() {
        return this.a.getThrowable();
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasComplete() {
        return this.a.hasComplete();
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasObservers() {
        return this.a.hasObservers();
    }

    @Override // X.AbstractC1633080sUR
    public final boolean hasThrowable() {
        return this.a.hasThrowable();
    }

    public final void LIZJ() {
        C1633050sUO<Object> c1633050sUO;
        while (true) {
            synchronized (this) {
                c1633050sUO = this.c;
                if (c1633050sUO == null) {
                    this.b = false;
                    return;
                }
                this.c = null;
            }
            c1633050sUO.LIZJ(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.d) {
            return;
        }
        synchronized (this) {
            if (this.d) {
                return;
            }
            this.d = true;
            if (this.b) {
                C1633050sUO<Object> c1633050sUO = this.c;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.c = c1633050sUO;
                }
                c1633050sUO.LIZIZ(NotificationLite.complete());
                return;
            }
            this.b = true;
            this.a.onComplete();
        }
    }

    public C1633060sUP(AbstractC1633080sUR<T> abstractC1633080sUR) {
        this.a = abstractC1633080sUR;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.a.subscribe(observer);
    }

    @Override // X.InterfaceC1633090sUS, io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.a);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.d) {
                this.d = true;
                if (this.b) {
                    C1633050sUO<Object> c1633050sUO = this.c;
                    if (c1633050sUO == null) {
                        c1633050sUO = new C1633050sUO<>();
                        this.c = c1633050sUO;
                    }
                    c1633050sUO.LIZ[0] = NotificationLite.error(th);
                    return;
                }
                this.b = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.LIZJ(th);
            } else {
                this.a.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.d) {
            return;
        }
        synchronized (this) {
            if (this.d) {
                return;
            }
            if (this.b) {
                C1633050sUO<Object> c1633050sUO = this.c;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.c = c1633050sUO;
                }
                NotificationLite.next(t2);
                c1633050sUO.LIZIZ(t2);
                return;
            }
            this.b = true;
            this.a.onNext(t2);
            LIZJ();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        boolean z = true;
        if (!this.d) {
            synchronized (this) {
                if (!this.d) {
                    if (this.b) {
                        C1633050sUO<Object> c1633050sUO = this.c;
                        if (c1633050sUO == null) {
                            c1633050sUO = new C1633050sUO<>();
                            this.c = c1633050sUO;
                        }
                        c1633050sUO.LIZIZ(NotificationLite.disposable(disposable));
                        return;
                    }
                    this.b = true;
                    z = false;
                }
                if (!z) {
                    this.a.onSubscribe(disposable);
                    LIZJ();
                    return;
                }
            }
        }
        disposable.dispose();
    }
}
