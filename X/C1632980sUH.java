package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632980sUH<T> implements Observer<T> {
    public final Observer<? super T> a;
    public final ArrayCompositeDisposable b;
    public Disposable c;
    public volatile boolean d;
    public boolean e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b.dispose();
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.b.dispose();
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.e) {
            this.a.onNext(t2);
        } else {
            if (!this.d) {
                return;
            }
            this.e = true;
            this.a.onNext(t2);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.b.setResource(0, disposable);
        }
    }

    public C1632980sUH(C1633020sUL c1633020sUL, ArrayCompositeDisposable arrayCompositeDisposable) {
        this.a = c1633020sUL;
        this.b = arrayCompositeDisposable;
    }
}
