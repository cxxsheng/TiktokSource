package X;

import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21182217o9 implements Function1<?, ExtraResponse<IIncomeBalanceInfoDy, C21171817mT>> {
    public static final C21182217o9 a = new C21182217o9();

    @Override // kotlin.jvm.functions.Function1
    public final ExtraResponse<IIncomeBalanceInfoDy, C21171817mT> invoke(Object obj) {
        ExtraResponse<IIncomeBalanceInfoDy, C21171817mT> it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IIncomeBalanceInfoDy iIncomeBalanceInfoDy = it.LIZJ;
        EXTRA extra = it.LIZLLL;
        if ((iIncomeBalanceInfoDy instanceof IIncomeBalanceInfoDy) && (extra instanceof C21171817mT)) {
            return it;
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }
}
