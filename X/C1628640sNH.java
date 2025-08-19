package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628640sNH<T> implements Observer<T>, Disposable {
    public final Observer<? super T> a;
    public final Predicate<? super T> b;
    public Disposable c;
    public boolean d;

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
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        if (this.d) {
            this.a.onNext(t2);
            return;
        }
        try {
            if (this.b.test(t2)) {
                return;
            }
            this.d = true;
            this.a.onNext(t2);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.c.dispose();
            this.a.onError(th);
        }
    }

    public C1628640sNH(Observer<? super T> observer, Predicate<? super T> predicate) {
        this.a = observer;
        this.b = predicate;
    }
}
