package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class PromotionShopCommentStruct implements Serializable {

    @SerializedName("good_count")
    public final Long goodCount;

    @SerializedName("praise_rate")
    public final Long praiseRate;

    @SerializedName("tags")
    public final List<PromotionProductCommentTagStruct> shopCommentTags;

    @SerializedName("total_count")
    public final Long totalCount;

    public final Long getGoodCount() {
        return this.goodCount;
    }

    public final Long getPraiseRate() {
        return this.praiseRate;
    }

    public final List<PromotionProductCommentTagStruct> getShopCommentTags() {
        return this.shopCommentTags;
    }

    public final Long getTotalCount() {
        return this.totalCount;
    }
}
