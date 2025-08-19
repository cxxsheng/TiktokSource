package X;

import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630510sQI<T, R> implements SingleObserver<T> {
    public final SingleObserver<? super R> a;
    public final Function<? super T, ? extends R> b;

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        this.a.onSubscribe(disposable);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t2) throws Throwable {
        try {
            R rApply = this.b.apply(t2);
            ObjectHelper.requireNonNull(rApply, "The mapper function returned a null value.");
            this.a.onSuccess(rApply);
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            onError(th);
        }
    }

    public C1630510sQI(SingleObserver<? super R> singleObserver, Function<? super T, ? extends R> function) {
        this.a = singleObserver;
        this.b = function;
    }
}
