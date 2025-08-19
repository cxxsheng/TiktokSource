package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ChipData implements Serializable {

    @SerializedName("biz_tag")
    public String bizTag;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("scene_tag")
    public String sceneTag;

    public final String getBizTag() {
        return this.bizTag;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setSceneTag(String str) {
        this.sceneTag = str;
    }
}
