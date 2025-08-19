package com.bytedance.android.ec.model.response.anchorv3;

/* loaded from: classes53.dex */
public final class PromotionDiscountLabelKt {
    public static final int getCashRebate(PromotionDiscountLabel promotionDiscountLabel) {
        if (promotionDiscountLabel == null) {
            return 0;
        }
        int type = promotionDiscountLabel.getType();
        if (type != 2) {
            if (type != 3) {
                if (type != 4) {
                    return 0;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }
}
