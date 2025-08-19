package X;

import Y.AFunctionS462S0100000_29;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368330lbQ extends AbstractC413570G3k<C1368300lbN> implements C0G4H {
    public final C0G4H LIZ;
    public final C0G4H LIZIZ;

    @Override // X.C0G4Y
    public final Observable<C1368300lbN> LJFF() {
        Observable<C1368300lbN> observableSwitchIfEmpty = this.LIZIZ.request().onErrorResumeNext(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(88), 12)).switchIfEmpty(this.LIZ.request().onErrorResumeNext(new AFunctionS462S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(87), 12)));
        Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
        return observableSwitchIfEmpty;
    }

    public C1368330lbQ(C1368350lbS localFetcher, C1368340lbR remoteFetcher) {
        Intrinsics.checkNotNullParameter(localFetcher, "localFetcher");
        Intrinsics.checkNotNullParameter(remoteFetcher, "remoteFetcher");
        this.LIZ = localFetcher;
        this.LIZIZ = remoteFetcher;
    }
}
