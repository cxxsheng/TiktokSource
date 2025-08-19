package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629410sOW<T> implements InterfaceC1629370sOS<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final Predicate<? super T> b;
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
            if (this.b.test(t2)) {
                this.a.onSuccess(t2);
            } else {
                this.a.onComplete();
            }
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    public C1629410sOW(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, Predicate<? super T> predicate) {
        this.a = interfaceC1629370sOS;
        this.b = predicate;
    }
}
