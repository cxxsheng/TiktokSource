package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PriceDescription implements Serializable {

    @SerializedName("style_type")
    public final Integer styleType = 1;

    @SerializedName("text")
    public final String text;

    public final Integer getStyleType() {
        return this.styleType;
    }

    public final String getText() {
        return this.text;
    }
}
