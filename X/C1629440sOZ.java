package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629440sOZ<T> implements InterfaceC1629370sOS<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final Predicate<? super Throwable> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) {
        this.a.onSuccess(t2);
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.c, disposable)) {
            this.c = disposable;
            this.a.onSubscribe(this);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) throws Throwable {
        try {
            if (this.b.test(th)) {
                this.a.onComplete();
            } else {
                this.a.onError(th);
            }
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            this.a.onError(new CompositeException(th, th2));
        }
    }

    public C1629440sOZ(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, Predicate<? super Throwable> predicate) {
        this.a = interfaceC1629370sOS;
        this.b = predicate;
    }
}
