package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SkuHighlightItem implements Serializable {

    @SerializedName("end_index")
    public final Integer endIndex;

    @SerializedName("start_index")
    public final Integer startIndex;

    public final Integer getEndIndex() {
        return this.endIndex;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }
}
