package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class BaseInfo implements Serializable {

    @SerializedName("combination_id")
    public final String combinationId;

    @SerializedName("combination_title")
    public final String combinationTitle;

    @SerializedName("recommend_content")
    public final String recommendContent;

    public final String getCombinationId() {
        return this.combinationId;
    }

    public final String getCombinationTitle() {
        return this.combinationTitle;
    }

    public final String getRecommendContent() {
        return this.recommendContent;
    }
}
