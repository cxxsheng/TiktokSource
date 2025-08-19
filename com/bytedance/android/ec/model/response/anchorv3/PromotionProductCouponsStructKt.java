package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductCouponsStructKt {
    public static final String getIsShow(PromotionProductCouponsStruct promotionProductCouponsStruct) {
        List<PromotionDiscountLabel> discountLabels;
        if (promotionProductCouponsStruct != null && (discountLabels = promotionProductCouponsStruct.getDiscountLabels()) != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(discountLabels, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(31), 30, null);
        }
        return null;
    }

    public static final String getKolUserTag(PromotionProductCouponsStruct promotionProductCouponsStruct) {
        List<PromotionDiscountLabel> discountLabels;
        if (promotionProductCouponsStruct != null && (discountLabels = promotionProductCouponsStruct.getDiscountLabels()) != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(discountLabels, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(32), 30, null);
        }
        return null;
    }

    public static final String getCouponsId(PromotionProductCouponsStruct promotionProductCouponsStruct) {
        String strSubstring;
        String str;
        List<PromotionDiscountLabel> discountLabels;
        StringBuilder sb = new StringBuilder();
        if (promotionProductCouponsStruct != null && (discountLabels = promotionProductCouponsStruct.getDiscountLabels()) != null) {
            for (PromotionDiscountLabel promotionDiscountLabel : discountLabels) {
                if (promotionDiscountLabel.getType() == 1 && promotionDiscountLabel.getId() != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(promotionDiscountLabel.getId());
                    sb2.append(',');
                    sb.append(StringBuilderCache.release(sb2));
                }
            }
        }
        if (sb.length() == 0) {
            strSubstring = sb.toString();
            str = "toString(...)";
        } else {
            strSubstring = sb.substring(0, sb.length() - 1);
            str = "substring(...)";
        }
        Intrinsics.checkNotNullExpressionValue(strSubstring, str);
        return strSubstring;
    }
}
