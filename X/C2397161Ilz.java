package X;

import Y.AActionS611S0100000_53;
import Y.AConsumerS140S0100000_53;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import java.util.Map;

/* renamed from: X.1Ilz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2397161Ilz<T> implements InterfaceC1631540sRx<T> {
    public final C1624860sHB a;

    @Override // X.InterfaceC1632150sSw
    public final Flowable LIZIZ(Flowable flowable) {
        return flowable;
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> maybe) {
        return maybe.doOnSubscribe(new AConsumerS140S0100000_53(this, 5)).doOnError(new AConsumerS140S0100000_53(this, 4)).doOnComplete(new AActionS611S0100000_53(this, 0));
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<T> apply(Single<T> single) {
        return single.doOnSubscribe(new AConsumerS140S0100000_53(this, 3)).doOnError(new AConsumerS140S0100000_53(this, 2)).doOnSuccess(new AConsumerS140S0100000_53(this, 1));
    }

    @Override // X.InterfaceC1631300sRZ
    public final Completable LIZ(Completable completable) {
        return completable.doOnSubscribe(new AConsumerS140S0100000_53(this, 9)).doOnError(new AConsumerS140S0100000_53(this, 8)).doOnComplete(new AActionS611S0100000_53(this, 2));
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        return observable.doOnSubscribe(new AConsumerS140S0100000_53(this, 0)).doOnError(new AConsumerS140S0100000_53(this, 7)).doOnComplete(new AActionS611S0100000_53(this, 1)).doOnNext(new AConsumerS140S0100000_53(this, 6));
    }

    public C2397161Ilz(String str, Map<String, String> map) {
        C1624860sHB c1624860sHB = new C1624860sHB(str);
        if (map != null) {
            c1624860sHB.e = map;
        }
        this.a = c1624860sHB;
    }
}
