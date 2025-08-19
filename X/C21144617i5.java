package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144617i5 implements C07VH, InterfaceC21144717i6 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21144717i6
    public final C21145017i9 LJJJJL() {
        C21145017i9 c21145017i9 = C21145117iA.LIZ;
        if (c21145017i9 == null) {
            C21223317um.LIZ("Recharge/DealSetMemoryCache", "cache miss");
            return c21145017i9;
        }
        C21223317um.LIZ("Recharge/DealSetMemoryCache", "cache hit");
        return c21145017i9;
    }

    @Override // X.InterfaceC21144717i6
    public final Single<InterfaceC21156717k2> LIZLLL(C21144217i1 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        List<InterfaceC21144417i3> list = C21144017hz.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestDealSet, ");
        sb.append(C21144017hz.LIZIZ(requestParams));
        C21223317um.LIZ("Recharge/DealSetApiDataSource", StringBuilderCache.release(sb));
        Single<InterfaceC21156717k2> singleDoOnSuccess = C21144017hz.LJ(new AObjectS521S0100000_43(requestParams, 2)).doOnSuccess(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(requestParams, 15), 38));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }
}
