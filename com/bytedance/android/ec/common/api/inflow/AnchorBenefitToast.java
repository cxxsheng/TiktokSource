package com.bytedance.android.ec.common.api.inflow;

import X.C1028370cl6;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes18.dex */
public final class AnchorBenefitToast implements Serializable {
    public static final C1028370cl6 Companion = new Object() { // from class: X.0cl6
    };

    @SerializedName("benefit_type")
    public final String benefitType;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("result_type")
    public final String resultType;

    @SerializedName("tip")
    public final String tip;

    @SerializedName("track_param")
    public final Map<String, String> trackParams;

    public final String getBenefitType() {
        return this.benefitType;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getResultType() {
        return this.resultType;
    }

    public final String getTip() {
        return this.tip;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }
}
