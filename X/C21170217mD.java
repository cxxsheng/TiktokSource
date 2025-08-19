package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21170217mD implements C07VH, InterfaceC21176817nH {
    public final InterfaceC21145717iG a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21176817nH
    public final Observable<C21189917pO> observeBalanceInfo() {
        Observable<C21189917pO> map = C21180417nr.LIZ(this.a.LJJJJI(), true).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 532), 118));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public C21170217mD(InterfaceC21145717iG walletBalanceService) {
        Intrinsics.checkNotNullParameter(walletBalanceService, "walletBalanceService");
        this.a = walletBalanceService;
    }

    @Override // X.InterfaceC21176817nH
    public final Single<C21189917pO> updateBalanceInfo(C21189817pN request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Single<C21189917pO> singleSingleOrError = this.a.LJJJJJ(new C11II(request.LIZ(), null)).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 531), 117)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }
}
