package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class RightTagEventParam implements Serializable {

    @SerializedName("product_tag")
    public final String productTag;

    @SerializedName("product_tag_text")
    public final String productTagText;

    public final String getProductTag() {
        return this.productTag;
    }

    public final String getProductTagText() {
        return this.productTagText;
    }
}
