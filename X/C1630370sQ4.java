package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* renamed from: X.0sQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630370sQ4<T, U> extends Single<U> implements InterfaceC1358750lLy<U> {
    public final ObservableSource<T> a;
    public final Callable<? extends U> b;
    public final BiConsumer<? super U, ? super T> c;

    @Override // X.InterfaceC1358750lLy
    public final Observable<U> LIZJ() {
        final ObservableSource<T> observableSource = this.a;
        final Callable<? extends U> callable = this.b;
        final BiConsumer<? super U, ? super T> biConsumer = this.c;
        AbstractObservableWithUpstream<T, U> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, U>(observableSource, callable, biConsumer) { // from class: X.0sQ5
            public final Callable<? extends U> a;
            public final BiConsumer<? super U, ? super T> b;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super U> observer) {
                try {
                    U uCall = this.a.call();
                    ObjectHelper.requireNonNull(uCall, "The initialSupplier returned a null value");
                    this.source.subscribe(new C1630390sQ6(observer, uCall, this.b));
                } catch (Throwable th) {
                    EmptyDisposable.error(th, observer);
                }
            }

            {
                this.a = callable;
                this.b = biConsumer;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super U> singleObserver) {
        try {
            U uCall = this.b.call();
            ObjectHelper.requireNonNull(uCall, "The initialSupplier returned a null value");
            this.a.subscribe(new C1630360sQ3(singleObserver, uCall, this.c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, singleObserver);
        }
    }

    public C1630370sQ4(ObservableSource<T> observableSource, Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        this.a = observableSource;
        this.b = callable;
        this.c = biConsumer;
    }
}
