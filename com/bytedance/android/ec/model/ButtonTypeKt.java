package com.bytedance.android.ec.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ButtonTypeKt {
    public static final boolean isAuctionPromotion(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType == ButtonType.Auction) {
            return true;
        }
        return false;
    }

    public static final boolean isDepositPresalePromotion(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType == ButtonType.DepositPresale) {
            return true;
        }
        return false;
    }

    public static final boolean isGroupBuy(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType == ButtonType.GroupBuy) {
            return true;
        }
        return false;
    }

    public static final boolean isMatchPurchase(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType == ButtonType.MatchPurchase) {
            return true;
        }
        return false;
    }

    public static final boolean isSecKillProduct(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType == ButtonType.Seckill) {
            return true;
        }
        return false;
    }

    public static final boolean isAppointPromotion(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType != ButtonType.TimingSale && buttonType != ButtonType.TimingSaleAppointed && buttonType != ButtonType.TimingSaleNotAppointed) {
            return false;
        }
        return true;
    }

    public static final boolean isDepositPresaleAppointPromotion(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType != ButtonType.DepositPresaleAppointed && buttonType != ButtonType.DepositPresaleNotAppointed) {
            return false;
        }
        return true;
    }

    public static final boolean isGroupBuyPromotion(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<this>");
        if (buttonType != ButtonType.GroupBuy && buttonType != ButtonType.GroupBuyAlone) {
            return false;
        }
        return true;
    }

    public static final ButtonType getButtonType(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return ButtonType.NORMAL;
            }
            if (num.intValue() == 140) {
                return ButtonType.TimingSale;
            }
            if (num.intValue() == 141) {
                return ButtonType.TimingSaleAppointed;
            }
            if (num.intValue() == 142) {
                return ButtonType.TimingSaleNotAppointed;
            }
            if (num.intValue() == 72) {
                return ButtonType.MillionSubsid;
            }
            if (num.intValue() == 12) {
                return ButtonType.Auction;
            }
            if (num.intValue() == 7) {
                return ButtonType.Seckill;
            }
            if (num.intValue() == 120) {
                return ButtonType.GroupBuy;
            }
            if (num.intValue() == 121) {
                return ButtonType.GroupBuyAlone;
            }
            if (num.intValue() == 10) {
                return ButtonType.DepositPresale;
            }
            if (num.intValue() == 101) {
                return ButtonType.DepositPresaleAppointed;
            }
            if (num.intValue() == 102) {
                return ButtonType.DepositPresaleNotAppointed;
            }
            if (num.intValue() == 14) {
                return ButtonType.UserLimit;
            }
            if (num.intValue() == 2) {
                return ButtonType.Presale;
            }
            if (num.intValue() == 3) {
                return ButtonType.DepositFindGoods;
            }
            if (num.intValue() == 13) {
                return ButtonType.MultiChannelSale;
            }
            if (num.intValue() == 15) {
                return ButtonType.MatchPurchase;
            }
        }
        return ButtonType.NORMAL;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e A[PHI: r3
      0x003e: PHI (r3v1 long) = (r3v0 long), (r3v4 long) binds: [B:23:0x003b, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean isInSecKillActivity(com.bytedance.android.ec.model.ButtonType r7, com.bytedance.android.ec.model.ButtonTime r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = isSecKillProduct(r7)
            r7 = 0
            if (r0 != 0) goto Ld
            return r7
        Ld:
            r5 = 0
            if (r8 == 0) goto L38
            java.lang.Long r0 = r8.getServerTime()
            if (r0 == 0) goto L39
            long r3 = r0.longValue()
        L1b:
            java.lang.Long r0 = r8.getPreBeginTime()
            if (r0 == 0) goto L3e
            long r1 = r0.longValue()
        L25:
            java.lang.Long r0 = r8.getEndTime()
            if (r0 == 0) goto L2f
            long r5 = r0.longValue()
        L2f:
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L38
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L38
            r7 = 1
        L38:
            return r7
        L39:
            r3 = 0
            if (r8 == 0) goto L3e
            goto L1b
        L3e:
            r1 = 0
            if (r8 == 0) goto L2f
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.model.ButtonTypeKt.isInSecKillActivity(com.bytedance.android.ec.model.ButtonType, com.bytedance.android.ec.model.ButtonTime):boolean");
    }
}
