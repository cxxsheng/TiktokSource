package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629360sOR<T> implements Observer<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final long b;
    public Disposable c;
    public long d;
    public boolean e;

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
        if (!this.e) {
            this.e = true;
            this.a.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.e = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.e) {
            return;
        }
        long j = this.d;
        if (j == this.b) {
            this.e = true;
            this.c.dispose();
            this.a.onSuccess(t2);
            return;
        }
        this.d = j + 1;
    }

    public C1629360sOR(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, long j) {
        this.a = interfaceC1629370sOS;
        this.b = j;
    }
}
