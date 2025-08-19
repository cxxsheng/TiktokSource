package X;

import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144817i7 {
    public static final Single<InterfaceC21156717k2> LIZ(InterfaceC21144717i6 interfaceC21144717i6) {
        Intrinsics.checkNotNullParameter(interfaceC21144717i6, "<this>");
        C21145017i9 c21145017i9LJJJJL = interfaceC21144717i6.LJJJJL();
        if (c21145017i9LJJJJL != null) {
            Single<InterfaceC21156717k2> singleJust = Single.just(c21145017i9LJJJJL.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
            return singleJust;
        }
        return interfaceC21144717i6.LIZLLL(new C21144217i1(0L, Entrance.Recharge, FetchFrom.RechargePanel));
    }
}
