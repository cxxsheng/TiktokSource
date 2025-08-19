package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class BizExtendParam implements Serializable {

    @SerializedName("check_callback")
    public String checkCallback;

    @SerializedName("detail_cover")
    public ECUrlModel detailCover;

    @SerializedName("dynamic_recommend_index")
    public Integer dynamicRecommendIndex;

    @SerializedName("leaf_category")
    public String leafCategory;

    public final String getCheckCallback() {
        return this.checkCallback;
    }

    public final ECUrlModel getDetailCover() {
        return this.detailCover;
    }

    public final Integer getDynamicRecommendIndex() {
        return this.dynamicRecommendIndex;
    }

    public final String getLeafCategory() {
        return this.leafCategory;
    }

    public final void setCheckCallback(String str) {
        this.checkCallback = str;
    }

    public final void setDetailCover(ECUrlModel eCUrlModel) {
        this.detailCover = eCUrlModel;
    }

    public final void setDynamicRecommendIndex(Integer num) {
        this.dynamicRecommendIndex = num;
    }

    public final void setLeafCategory(String str) {
        this.leafCategory = str;
    }
}
