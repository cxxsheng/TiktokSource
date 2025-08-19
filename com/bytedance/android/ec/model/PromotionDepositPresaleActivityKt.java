package com.bytedance.android.ec.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionDepositPresaleActivityKt {
    public static final String getStatus(PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        Intrinsics.checkNotNullParameter(promotionDepositPresaleActivity, "<this>");
        if (isInDepositPresale(promotionDepositPresaleActivity)) {
            return "sale";
        }
        if (promotionDepositPresaleActivity.getAppointStatus() == 2) {
            return "reserved";
        }
        return "wait_reserve";
    }

    public static final boolean isInDepositPresale(PromotionDepositPresaleActivity promotionDepositPresaleActivity) {
        Intrinsics.checkNotNullParameter(promotionDepositPresaleActivity, "<this>");
        long beginTime = promotionDepositPresaleActivity.getBeginTime();
        long endTime = promotionDepositPresaleActivity.getEndTime();
        long currentTime = promotionDepositPresaleActivity.getCurrentTime();
        if (beginTime > currentTime || currentTime > endTime) {
            return false;
        }
        return true;
    }
}
