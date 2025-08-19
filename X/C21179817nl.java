package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21179817nl implements InterfaceC21183217oJ {
    public final InterfaceC21181217nz LIZ;
    public final InterfaceC21145817iH LIZIZ;

    @Override // X.InterfaceC21183217oJ
    public final Observable<C21180917nw> observeExchangeInfo() {
        Observable<C21180917nw> map = C21180417nr.LIZ(this.LIZIZ.LIZ(), true).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 376), 97));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public C21179817nl(InterfaceC21181217nz balanceRepository) {
        C21171317mO userIncomeRepository = C21171317mO.LIZ;
        Intrinsics.checkNotNullParameter(balanceRepository, "balanceRepository");
        Intrinsics.checkNotNullParameter(userIncomeRepository, "userIncomeRepository");
        this.LIZ = balanceRepository;
        this.LIZIZ = userIncomeRepository;
    }

    @Override // X.InterfaceC21183217oJ
    public final Observable<C21180917nw> LJFF(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable map = this.LIZIZ.LIZIZ().map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 375), 96));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.17ob] */
    public final C21180917nw LIZ(C21174217mr c21174217mr) {
        C21180917nw c21180917nw = new C21180917nw();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lLIZIZ = this.LIZ.LIZIZ(C21178417nX.LIZ());
        if (lLIZIZ != null) {
            linkedHashMap.put("", C21191317pc.LIZ(lLIZIZ.longValue()));
        }
        Long lLIZIZ2 = this.LIZ.LIZIZ(C21188717pC.LIZ);
        if (lLIZIZ2 != null) {
            linkedHashMap.put("cash", C21191317pc.LIZ(lLIZIZ2.longValue()));
        }
        Long lLIZIZ3 = this.LIZ.LIZIZ(C21189017pF.LIZ);
        if (lLIZIZ3 != null) {
            linkedHashMap.put("gold", C21191317pc.LIZ(lLIZIZ3.longValue()));
        }
        Long lLIZIZ4 = this.LIZ.LIZIZ(C21188817pD.LIZ);
        if (lLIZIZ4 != null) {
            linkedHashMap.put("equivalent_cash", C21191317pc.LIZ(lLIZIZ4.longValue()));
        }
        c21180917nw.LIZ(linkedHashMap);
        IIncomeRebateData rebateData = c21174217mr.LIZ.getRebateData();
        if (rebateData != null) {
            ?? r2 = new Object() { // from class: X.17ob

                @SerializedName("rebate_limit")
                public long LIZ;

                @SerializedName("gift_amount")
                public long LIZIZ;

                @SerializedName("left_amount")
                public long LIZJ;

                public final void LIZ(long j) {
                    this.LIZIZ = j;
                }

                public final void LIZIZ(long j) {
                    this.LIZJ = j;
                }

                public final void LIZJ(long j) {
                    this.LIZ = j;
                }
            };
            r2.LIZJ(rebateData.getRebateLimit());
            r2.LIZ(rebateData.getGiftAmount());
            r2.LIZIZ(rebateData.getLeftAmount());
            c21180917nw.LIZIZ(r2);
        }
        return c21180917nw;
    }
}
