package com.bytedance.android.ec.hybrid.list.entity.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ImageConfig implements Serializable {

    @SerializedName("biz_tag")
    public final String bizTag;

    @SerializedName("scene_tag")
    public final String sceneTag;

    public final String getBizTag() {
        return this.bizTag;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }
}
