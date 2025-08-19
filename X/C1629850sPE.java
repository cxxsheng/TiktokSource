package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sPE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629850sPE<T, R> implements InterfaceC1629370sOS<T>, Disposable {
    public final InterfaceC1629370sOS<? super R> a;
    public final Function<? super T, ? extends R> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        Disposable disposable = this.c;
        this.c = DisposableHelper.DISPOSED;
        disposable.dispose();
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) throws Throwable {
        try {
            R rApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(rApply, "The mapper returned a null item");
            this.a.onSuccess(rApply);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    public C1629850sPE(InterfaceC1629370sOS<? super R> interfaceC1629370sOS, Function<? super T, ? extends R> function) {
        this.a = interfaceC1629370sOS;
        this.b = function;
    }
}
