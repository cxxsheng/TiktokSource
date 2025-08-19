package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductCommentPhotoStruct implements Serializable {

    @SerializedName("height")
    public final long height;

    @SerializedName("thumbnail")
    public final String thumbnail;

    @SerializedName("url")
    public final String url;

    @SerializedName("width")
    public final long width;

    public final PromotionProductCommentPhotoStruct copy(String str, String str2, long j, long j2) {
        return new PromotionProductCommentPhotoStruct(str, str2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentPhotoStruct)) {
            return false;
        }
        PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct = (PromotionProductCommentPhotoStruct) obj;
        return Intrinsics.areEqual(this.url, promotionProductCommentPhotoStruct.url) && Intrinsics.areEqual(this.thumbnail, promotionProductCommentPhotoStruct.thumbnail) && this.width == promotionProductCommentPhotoStruct.width && this.height == promotionProductCommentPhotoStruct.height;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thumbnail;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.width;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.height;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductCommentPhotoStruct(url=");
        sb.append(this.url);
        sb.append(", thumbnail=");
        sb.append(this.thumbnail);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getWidth() {
        return this.width;
    }

    public PromotionProductCommentPhotoStruct() {
        this(null, null, 0L, 0L);
    }

    public PromotionProductCommentPhotoStruct(String str, String str2, long j, long j2) {
        this.url = str;
        this.thumbnail = str2;
        this.width = j;
        this.height = j2;
    }
}
