package X;

import com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond;
import com.bytedance.android.livesdkapi.depend.model.IChargeDeal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21173417mj {
    public static final C21165317lQ LIZ(ICustomDiamond iCustomDiamond) {
        Intrinsics.checkNotNullParameter(iCustomDiamond, "<this>");
        long id = iCustomDiamond.getId();
        long minPrice = iCustomDiamond.getMinPrice();
        long maxPrice = iCustomDiamond.getMaxPrice();
        String describe = iCustomDiamond.getDescribe();
        String str = "";
        if (describe == null) {
            describe = "";
        }
        float diamondCountRate = iCustomDiamond.getDiamondCountRate();
        int rewardDiamondCount = iCustomDiamond.getRewardDiamondCount();
        String couponId = iCustomDiamond.getCouponId();
        if (couponId != null) {
            str = couponId;
        }
        return new C21165317lQ(id, 0L, rewardDiamondCount, describe, "", minPrice, maxPrice, diamondCountRate, str, false);
    }

    public static final C21156817k3 LIZIZ(IChargeDeal iChargeDeal) {
        Intrinsics.checkNotNullParameter(iChargeDeal, "<this>");
        long id = iChargeDeal.getId();
        long price = iChargeDeal.getPrice();
        int diamondCount = iChargeDeal.getDiamondCount();
        int rewardDiamondCount = iChargeDeal.getRewardDiamondCount();
        String describe = iChargeDeal.getDescribe();
        boolean zIsCustomizedDiamond = iChargeDeal.isCustomizedDiamond();
        int discountPrice = iChargeDeal.getDiscountPrice();
        int exchangePrice = iChargeDeal.getExchangePrice();
        String diamondSignInfo = iChargeDeal.getDiamondSignInfo();
        String str = "";
        if (diamondSignInfo == null) {
            diamondSignInfo = "";
        }
        String iapProductId = iChargeDeal.getIapProductId();
        if (iapProductId != null) {
            str = iapProductId;
        }
        return new C21156817k3(id, price, diamondCount, rewardDiamondCount, describe, str, zIsCustomizedDiamond, discountPrice, exchangePrice, diamondSignInfo);
    }
}
