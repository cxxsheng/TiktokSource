package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* renamed from: X.0sTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632630sTi<T, U, V> implements Observer<T>, Disposable {
    public final Observer<? super V> a;
    public final Iterator<U> b;
    public final BiFunction<? super T, ? super U, ? extends V> c;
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
        this.a.onComplete();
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
    public final void onNext(T t2) throws Throwable {
        if (this.e) {
            return;
        }
        try {
            U next = this.b.next();
            ObjectHelper.requireNonNull(next, "The iterator returned a null value");
            try {
                V vApply = this.c.apply(t2, next);
                ObjectHelper.requireNonNull(vApply, "The zipper function returned a null value");
                this.a.onNext(vApply);
                try {
                    if (!this.b.hasNext()) {
                        this.e = true;
                        this.d.dispose();
                        this.a.onComplete();
                    }
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.e = true;
                    this.d.dispose();
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.e = true;
                this.d.dispose();
                this.a.onError(th2);
            }
        } catch (Throwable th3) {
            C19882812k3.LIZ(th3);
            this.e = true;
            this.d.dispose();
            this.a.onError(th3);
        }
    }

    public C1632630sTi(Observer<? super V> observer, Iterator<U> it, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        this.a = observer;
        this.b = it;
        this.c = biFunction;
    }
}
