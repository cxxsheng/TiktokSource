package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class PromotionPackDynamicResponse extends CommerceBaseResponse {

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    @SerializedName("promotion")
    public PromotionProductStruct promotion;

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final PromotionProductStruct getPromotion() {
        return this.promotion;
    }

    public final boolean isValid() {
        if (getStatusCode() == 0 && this.promotion != null) {
            return true;
        }
        return false;
    }

    public final void setPromotion(PromotionProductStruct promotionProductStruct) {
        this.promotion = promotionProductStruct;
    }
}
