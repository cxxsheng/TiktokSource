package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629010sNs<T, R> implements Function<Observable<T>, ObservableSource<R>> {
    public final Function<? super Observable<T>, ? extends ObservableSource<R>> a;
    public final Scheduler b;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        ObservableSource<R> observableSourceApply = this.a.apply(obj);
        ObjectHelper.requireNonNull(observableSourceApply, "The selector returned a null ObservableSource");
        return Observable.wrap(observableSourceApply).observeOn(this.b);
    }

    public C1629010sNs(Function<? super Observable<T>, ? extends ObservableSource<R>> function, Scheduler scheduler) {
        this.a = function;
        this.b = scheduler;
    }
}
