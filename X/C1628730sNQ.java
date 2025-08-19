package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628730sNQ<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public boolean b;
    public Disposable c;
    public long d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (!this.b) {
            this.b = true;
            this.c.dispose();
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.b) {
            RxJavaPlugins.LIZJ(th);
            return;
        }
        this.b = true;
        this.c.dispose();
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        boolean z;
        if (!this.b) {
            long j = this.d;
            long j2 = j - 1;
            this.d = j2;
            if (j > 0) {
                if (j2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.a.onNext(t2);
                if (z) {
                    onComplete();
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            if (this.d == 0) {
                this.b = true;
                disposable.dispose();
                EmptyDisposable.complete(this.a);
                return;
            }
            this.a.onSubscribe(this);
        }
    }

    public C1628730sNQ(Observer<? super T> observer, long j) {
        this.a = observer;
        this.d = j;
    }
}
