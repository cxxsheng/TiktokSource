package com.bytedance.android.ec.model.response;

import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionProductCommentAppendDTO implements Serializable {

    @SerializedName("comment_time")
    public final String commentTime;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("photos")
    public final List<PromotionProductCommentPhotoDTO> photos;

    @SerializedName("videos")
    public final List<PromotionVideoInfo> videos;

    @SerializedName("videos_v2")
    public final List<ECCommentVideo> videosV2;

    public final PromotionProductCommentAppendDTO copy(String str, List<PromotionProductCommentPhotoDTO> list, String str2, List<PromotionVideoInfo> list2, List<ECCommentVideo> list3) {
        return new PromotionProductCommentAppendDTO(str, list, str2, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentAppendDTO)) {
            return false;
        }
        PromotionProductCommentAppendDTO promotionProductCommentAppendDTO = (PromotionProductCommentAppendDTO) obj;
        return Intrinsics.areEqual(this.commentTime, promotionProductCommentAppendDTO.commentTime) && Intrinsics.areEqual(this.photos, promotionProductCommentAppendDTO.photos) && Intrinsics.areEqual(this.content, promotionProductCommentAppendDTO.content) && Intrinsics.areEqual(this.videos, promotionProductCommentAppendDTO.videos) && Intrinsics.areEqual(this.videosV2, promotionProductCommentAppendDTO.videosV2);
    }

    public int hashCode() {
        String str = this.commentTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<PromotionProductCommentPhotoDTO> list = this.photos;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PromotionVideoInfo> list2 = this.videos;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ECCommentVideo> list3 = this.videosV2;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductCommentAppendDTO(commentTime=");
        sb.append(this.commentTime);
        sb.append(", photos=");
        sb.append(this.photos);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", videos=");
        sb.append(this.videos);
        sb.append(", videosV2=");
        sb.append(this.videosV2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCommentTime() {
        return this.commentTime;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<PromotionProductCommentPhotoDTO> getPhotos() {
        return this.photos;
    }

    public final List<PromotionVideoInfo> getVideos() {
        return this.videos;
    }

    public final List<ECCommentVideo> getVideosV2() {
        return this.videosV2;
    }

    public PromotionProductCommentAppendDTO(String str, List<PromotionProductCommentPhotoDTO> list, String str2, List<PromotionVideoInfo> list2, List<ECCommentVideo> list3) {
        this.commentTime = str;
        this.photos = list;
        this.content = str2;
        this.videos = list2;
        this.videosV2 = list3;
    }
}
