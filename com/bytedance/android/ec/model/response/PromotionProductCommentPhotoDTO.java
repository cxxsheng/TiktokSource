package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class PromotionProductCommentPhotoDTO implements Serializable {

    @SerializedName("height")
    public final int height;

    @SerializedName("thumbnail")
    public final String thumbnail;

    @SerializedName("url")
    public final String url;

    @SerializedName("width")
    public final int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public PromotionProductCommentPhotoDTO(String str, String str2, int i, int i2) {
        this.url = str;
        this.thumbnail = str2;
        this.width = i;
        this.height = i2;
    }
}
