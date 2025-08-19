package com.bytedance.android.ec.common.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes7.dex */
public interface IPromotionListItemBtmHandler {
    String get3DBtm(Integer num);

    String getAddCartBtm(Integer num);

    String getButtonBtm(Integer num);

    String getGivenProductBtm(Integer num);

    String getGuideModuleBtm(Integer num);

    String getItemBtm(Integer num);

    String getMatchingBtm(Integer num);

    String getPlayBackBtm(Integer num);

    String getSimpleSkuBtm(Integer num);

    String getStepperBtm(Integer num);

    public static final class DefaultImpls {
        public static String getGuideModuleBtm(IPromotionListItemBtmHandler iPromotionListItemBtmHandler, Integer num) {
            if (num != null) {
                int iIntValue = num.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c9204.d31984_i");
                sb.append(iIntValue);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    return strRelease;
                }
            }
            return "c9204.d31984";
        }

        public static /* synthetic */ String getButtonBtm$default(IPromotionListItemBtmHandler iPromotionListItemBtmHandler, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iPromotionListItemBtmHandler.getButtonBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getButtonBtm");
        }

        public static /* synthetic */ String getItemBtm$default(IPromotionListItemBtmHandler iPromotionListItemBtmHandler, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                return iPromotionListItemBtmHandler.getItemBtm(num);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getItemBtm");
        }
    }
}
