package X;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableToList;
import io.reactivex.internal.util.ArrayListSupplier;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: X.0sQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630830sQo<T, U extends Collection<? super T>> extends Single<U> implements InterfaceC1630900sQv<U> {
    public final Flowable<T> a;
    public final Callable<U> b;

    @Override // X.InterfaceC1630900sQv
    public final Flowable<U> LIZ() {
        return new FlowableToList(this.a, this.b);
    }

    public C1630830sQo(Flowable<T> flowable) {
        Callable<U> callableAsCallable = ArrayListSupplier.asCallable();
        this.a = flowable;
        this.b = callableAsCallable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) throws Throwable {
        try {
            U uCall = this.b.call();
            ObjectHelper.requireNonNull(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.a.LJJIJIL(new C1630690sQa(singleObserver, uCall));
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, singleObserver);
        }
    }
}
