package com.bytedance.android.ec.model.playback;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ProductIndex implements Serializable {

    @SerializedName("index")
    public final int index;

    @SerializedName("promotion_id")
    public final String promotionId;

    public final int getIndex() {
        return this.index;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }
}
