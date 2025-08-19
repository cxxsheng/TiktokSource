package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: X.0sPM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629930sPM<T, U extends Collection<? super T>> extends Single<U> implements InterfaceC1358750lLy<U> {
    public final ObservableSource<T> a;
    public final Callable<U> b;

    @Override // X.InterfaceC1358750lLy
    public final Observable<U> LIZJ() {
        C1629940sPN c1629940sPN = new C1629940sPN(this.a, this.b);
        RxJavaPlugins.onAssembly(c1629940sPN);
        return c1629940sPN;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) throws Throwable {
        try {
            U uCall = this.b.call();
            ObjectHelper.requireNonNull(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.a.subscribe(new C1629920sPL(singleObserver, uCall));
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, singleObserver);
        }
    }

    public C1629930sPM(ObservableSource<T> observableSource, Callable<U> callable) {
        this.a = observableSource;
        this.b = callable;
    }

    public C1629930sPM(ObservableSource<T> observableSource, int i) {
        this.a = observableSource;
        this.b = new C0G7J(i);
    }
}
