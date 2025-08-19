package com.bytedance.android.ec.common.api.inflow;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class AnchorBenefitResponse implements Serializable {

    @SerializedName("banner")
    public final AnchorBenefitBanner banner;

    @SerializedName("toast")
    public final AnchorBenefitToast toast;

    public final AnchorBenefitBanner getBanner() {
        return this.banner;
    }

    public final AnchorBenefitToast getToast() {
        return this.toast;
    }
}
