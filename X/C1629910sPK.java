package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: X.0sPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629910sPK<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
    public final Observer<? super U> a;
    public final int b;
    public final Callable<U> c;
    public U d;
    public int e;
    public Disposable f;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.f.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        U u = this.d;
        if (u != null) {
            this.d = null;
            if (!u.isEmpty()) {
                this.a.onNext(u);
            }
            this.a.onComplete();
        }
    }

    public final boolean LIZ() throws Throwable {
        try {
            U uCall = this.c.call();
            ObjectHelper.requireNonNull(uCall, "Empty buffer supplied");
            this.d = uCall;
            return true;
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.d = null;
            Disposable disposable = this.f;
            if (disposable == null) {
                EmptyDisposable.error(th, this.a);
                return false;
            }
            disposable.dispose();
            this.a.onError(th);
            return false;
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.d = null;
        this.a.onError(th);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.f, disposable)) {
            this.f = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) throws Throwable {
        U u = this.d;
        if (u != null) {
            u.add(t2);
            int i = this.e + 1;
            this.e = i;
            if (i >= this.b) {
                this.a.onNext(u);
                this.e = 0;
                LIZ();
            }
        }
    }

    public C1629910sPK(Observer<? super U> observer, int i, Callable<U> callable) {
        this.a = observer;
        this.b = i;
        this.c = callable;
    }
}
