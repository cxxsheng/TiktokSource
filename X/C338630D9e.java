package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338630D9e {
    public static final String LIZIZ(PromotionProductStruct promotionProductStruct) {
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        if (promotionProductStruct.hasCoupon()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final String LIZ(PromotionProductStruct promotionProductStruct) {
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> listDiscounts;
        Intrinsics.checkNotNullParameter(promotionProductStruct, "<this>");
        PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
        if (privilegeInfo == null || (coupons = privilegeInfo.getCoupons()) == null || (listDiscounts = coupons.discounts()) == null || !(!listDiscounts.isEmpty())) {
            return "0";
        }
        int type = listDiscounts.get(0).getType();
        if (type != 2) {
            if (type != 3) {
                return "0";
            }
            return "2";
        }
        return ProfileManager.VERSION;
    }
}
