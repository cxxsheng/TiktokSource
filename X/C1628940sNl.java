package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* renamed from: X.0sNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628940sNl<T> implements Observer<T>, Disposable {
    public final SingleObserver<? super T> a;
    public final long b;
    public final T c;
    public Disposable d;
    public long e;
    public boolean f;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (!this.f) {
            this.f = true;
            T t2 = this.c;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.d, disposable)) {
            this.d = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.f) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.f = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.f) {
            return;
        }
        long j = this.e;
        if (j == this.b) {
            this.f = true;
            this.d.dispose();
            this.a.onSuccess(t2);
            return;
        }
        this.e = j + 1;
    }

    public C1628940sNl(SingleObserver<? super T> singleObserver, long j, T t2) {
        this.a = singleObserver;
        this.b = j;
        this.c = t2;
    }
}
