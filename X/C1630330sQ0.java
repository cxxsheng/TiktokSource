package X;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;

/* renamed from: X.0sQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630330sQ0<T> implements InterfaceC1629370sOS<T>, Disposable {
    public final InterfaceC1629370sOS<? super T> a;
    public final BiConsumer<? super T, ? super Throwable> b;
    public Disposable c;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override // X.InterfaceC1629370sOS
    public final void onComplete() throws Throwable {
        this.c = DisposableHelper.DISPOSED;
        try {
            this.b.accept(null, null);
            this.a.onComplete();
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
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
        this.c = DisposableHelper.DISPOSED;
        try {
            this.b.accept(t2, null);
            this.a.onSuccess(t2);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            this.a.onError(th);
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onError(Throwable th) throws Throwable {
        this.c = DisposableHelper.DISPOSED;
        try {
            this.b.accept(null, th);
        } catch (Throwable th2) {
            C19882812k3.LIZ(th2);
            th = new CompositeException(th, th2);
        }
        this.a.onError(th);
    }

    public C1630330sQ0(InterfaceC1629370sOS<? super T> interfaceC1629370sOS, BiConsumer<? super T, ? super Throwable> biConsumer) {
        this.a = interfaceC1629370sOS;
        this.b = biConsumer;
    }
}
