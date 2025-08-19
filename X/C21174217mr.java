package X;

import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.platform.business.model.IIncomeRebateData;
import com.bytedance.android.live.recharge.platform.business.model.income.IIncomeBalanceInfoDy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21174217mr implements C17O8 {
    public final IIncomeBalanceInfoDy LIZ;
    public final C21171817mT LIZIZ;

    @Override // X.C17O8
    public final ExchangeInfo LIZ() {
        int rebateLimit;
        int giftAmount;
        int leftAmount;
        int cashBalance = (int) this.LIZ.getCashBalance();
        int cashBalance2 = (int) (this.LIZ.getCashBalance() / 10);
        boolean z = this.LIZIZ.a;
        IIncomeRebateData rebateData = this.LIZ.getRebateData();
        if (rebateData != null) {
            rebateLimit = (int) rebateData.getRebateLimit();
        } else {
            rebateLimit = 0;
        }
        IIncomeRebateData rebateData2 = this.LIZ.getRebateData();
        if (rebateData2 != null) {
            giftAmount = (int) rebateData2.getGiftAmount();
        } else {
            giftAmount = 0;
        }
        IIncomeRebateData rebateData3 = this.LIZ.getRebateData();
        if (rebateData3 != null) {
            leftAmount = (int) rebateData3.getLeftAmount();
        } else {
            leftAmount = 0;
        }
        int maxCash = (int) this.LIZ.getMaxCash();
        int maxGoldCount = (int) this.LIZ.getMaxGoldCount();
        int goldBalance = (int) this.LIZ.getGoldBalance();
        C21171817mT c21171817mT = this.LIZIZ;
        return new ExchangeInfo(cashBalance, cashBalance2, z, null, rebateLimit, giftAmount, leftAmount, maxCash, maxGoldCount, goldBalance, c21171817mT.b, c21171817mT.c, c21171817mT.d, false, this.LIZ.getEquivalentCashValue());
    }

    public C21174217mr(IIncomeBalanceInfoDy data, C21171817mT extra) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = data;
        this.LIZIZ = extra;
    }
}
