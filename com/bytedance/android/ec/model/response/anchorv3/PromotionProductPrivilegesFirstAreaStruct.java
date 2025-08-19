package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductPrivilegesFirstAreaStruct implements Serializable {

    @SerializedName("text_config")
    public PromotionProductPrivilegesTextConfigStruct textConfig;

    public final PromotionProductPrivilegesTextConfigStruct getTextConfig() {
        return this.textConfig;
    }

    public final void setTextConfig(PromotionProductPrivilegesTextConfigStruct promotionProductPrivilegesTextConfigStruct) {
        this.textConfig = promotionProductPrivilegesTextConfigStruct;
    }
}
