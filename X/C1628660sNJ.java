package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* renamed from: X.0sNJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628660sNJ<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final long b;
    public final T c;
    public final boolean d;
    public Disposable e;
    public long f;
    public boolean g;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (!this.g) {
            this.g = true;
            T t2 = this.c;
            if (t2 == null) {
                if (this.d) {
                    this.a.onError(new NoSuchElementException());
                    return;
                }
            } else {
                this.a.onNext(t2);
            }
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.e, disposable)) {
            this.e = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.g) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.g = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.g) {
            return;
        }
        long j = this.f;
        if (j == this.b) {
            this.g = true;
            this.e.dispose();
            this.a.onNext(t2);
            this.a.onComplete();
            return;
        }
        this.f = j + 1;
    }

    public C1628660sNJ(Observer<? super T> observer, long j, T t2, boolean z) {
        this.a = observer;
        this.b = j;
        this.c = t2;
        this.d = z;
    }
}
