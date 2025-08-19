package com.bytedance.android.ec.common.api.inflow;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class AnchorBenefitBanner implements Serializable {

    @SerializedName("available_amount")
    public final String availableAmount;

    @SerializedName("benefit_schema")
    public final AnchorBenefitSchema benefitSchema;

    @SerializedName("benefit_type")
    public final String benefitType;

    @SerializedName("click_toast")
    public final AnchorBenefitToast clickToast;

    @SerializedName("earliest_available_expired_time")
    public final long earliestAvailableExpiredTime;

    @SerializedName("server_time")
    public final long serverTime;

    @SerializedName("text")
    public final String text;

    @SerializedName("track_param")
    public final Map<String, String> trackParams;

    public final String getAvailableAmount() {
        return this.availableAmount;
    }

    public final AnchorBenefitSchema getBenefitSchema() {
        return this.benefitSchema;
    }

    public final String getBenefitType() {
        return this.benefitType;
    }

    public final AnchorBenefitToast getClickToast() {
        return this.clickToast;
    }

    public final long getEarliestAvailableExpiredTime() {
        return this.earliestAvailableExpiredTime;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final String getText() {
        return this.text;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }
}
