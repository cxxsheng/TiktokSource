package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class PromotionProductCommentAppendStruct implements Serializable {

    @SerializedName("comment_time")
    public final String commentTime;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("photos")
    public final List<PromotionProductCommentPhotoStruct> photos;

    @SerializedName("videos")
    public final List<PromotionVideoInfo> videos;

    public final String getCommentTime() {
        return this.commentTime;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<PromotionProductCommentPhotoStruct> getPhotos() {
        return this.photos;
    }

    public final List<PromotionVideoInfo> getVideos() {
        return this.videos;
    }
}
