package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633020sUL<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public Disposable b;
    public boolean c;
    public C1633050sUO<Object> d;
    public volatile boolean e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    public final void LIZ() {
        Object[] objArr;
        while (true) {
            synchronized (this) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    this.c = false;
                    return;
                }
                this.d = null;
                Observer<? super T> observer = this.a;
                for (Object[] objArr2 = c1633050sUO.LIZ; objArr2 != null; objArr2 = objArr2[4]) {
                    for (int i = 0; i < 4 && (objArr = objArr2[i]) != null; i++) {
                        if (NotificationLite.acceptFull(objArr, observer)) {
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (this.c) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.d = c1633050sUO;
                }
                c1633050sUO.LIZIZ(NotificationLite.complete());
                return;
            }
            this.e = true;
            this.c = true;
            this.a.onComplete();
        }
    }

    public C1633020sUL(Observer<? super T> observer) {
        this.a = observer;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.e) {
                if (this.c) {
                    this.e = true;
                    C1633050sUO<Object> c1633050sUO = this.d;
                    if (c1633050sUO == null) {
                        c1633050sUO = new C1633050sUO<>();
                        this.d = c1633050sUO;
                    }
                    c1633050sUO.LIZ[0] = NotificationLite.error(th);
                    return;
                }
                this.e = true;
                this.c = true;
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
        if (this.e) {
            return;
        }
        if (t2 == null) {
            this.b.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            if (this.c) {
                C1633050sUO<Object> c1633050sUO = this.d;
                if (c1633050sUO == null) {
                    c1633050sUO = new C1633050sUO<>();
                    this.d = c1633050sUO;
                }
                NotificationLite.next(t2);
                c1633050sUO.LIZIZ(t2);
                return;
            }
            this.c = true;
            this.a.onNext(t2);
            LIZ();
        }
    }
}
