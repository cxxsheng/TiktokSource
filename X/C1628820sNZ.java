package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628820sNZ<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final Function<? super Throwable, ? extends T> b;
    public Disposable c;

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
        this.a.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        this.a.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) throws Throwable {
        try {
            T tApply = this.b.apply(th);
            if (tApply == null) {
                NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                nullPointerException.initCause(th);
                this.a.onError(nullPointerException);
            } else {
                this.a.onNext(tApply);
                this.a.onComplete();
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            this.a.onError(new CompositeException(th, th2));
        }
    }

    public C1628820sNZ(Observer<? super T> observer, Function<? super Throwable, ? extends T> function) {
        this.a = observer;
        this.b = function;
    }
}
