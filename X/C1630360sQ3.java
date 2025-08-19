package X;

import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630360sQ3<T, U> implements Observer<T>, Disposable {
    public final SingleObserver<? super U> a;
    public final BiConsumer<? super U, ? super T> b;
    public final U c;
    public Disposable d;
    public boolean e;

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
        if (this.e) {
            return;
        }
        this.e = true;
        this.a.onSuccess(this.c);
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
        try {
            this.b.accept(this.c, t2);
        } catch (Throwable th) {
            this.d.dispose();
            onError(th);
        }
    }

    public C1630360sQ3(SingleObserver<? super U> singleObserver, U u, BiConsumer<? super U, ? super T> biConsumer) {
        this.a = singleObserver;
        this.b = biConsumer;
        this.c = u;
    }
}
