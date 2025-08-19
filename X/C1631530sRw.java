package X;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631530sRw<T> implements ObservableTransformer<T, T>, SingleTransformer<T, T>, InterfaceC1632170sSy<T, T>, InterfaceC1632150sSw<T, T>, InterfaceC1631300sRZ {
    @Override // X.InterfaceC1631300sRZ
    public final Completable LIZ(Completable upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Completable completableObserveOn = upstream.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(completableObserveOn, "observeOn(...)");
        return completableObserveOn;
    }

    @Override // X.InterfaceC1632150sSw
    public final Flowable LIZIZ(Flowable upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Flowable<T> flowableObserveOn = upstream.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(flowableObserveOn, "observeOn(...)");
        return flowableObserveOn;
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Maybe<T> maybeObserveOn = upstream.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(maybeObserveOn, "observeOn(...)");
        return maybeObserveOn;
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<T> apply(Single<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Single<T> singleObserveOn = upstream.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        Observable<T> observableObserveOn = upstream.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
