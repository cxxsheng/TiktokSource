package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class PromotionProductCommentTagStruct implements Serializable {

    @SerializedName("count_number")
    public final Long countNumber;

    @SerializedName("id")
    public final Long id;

    @SerializedName("sentiment")
    public final Long sentiment;

    @SerializedName("tag_name")
    public final String tagName;

    @SerializedName("tag_version")
    public final long tagVersion;

    public final Long getCountNumber() {
        return this.countNumber;
    }

    public final Long getId() {
        return this.id;
    }

    public final Long getSentiment() {
        return this.sentiment;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final long getTagVersion() {
        return this.tagVersion;
    }
}
