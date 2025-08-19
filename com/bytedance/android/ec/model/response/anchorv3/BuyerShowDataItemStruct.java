package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyerShowDataItemStruct implements Serializable {

    @SerializedName("id")
    public final Long id;

    @SerializedName("photo_poster")
    public final PromotionProductCommentPhotoStruct photoPoster;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("video_poster")
    public final PromotionVideoInfo videoPoster;

    public final BuyerShowDataItemStruct copy(Long l, Integer num, PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct, PromotionVideoInfo promotionVideoInfo) {
        return new BuyerShowDataItemStruct(l, num, promotionProductCommentPhotoStruct, promotionVideoInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BuyerShowDataItemStruct)) {
            return false;
        }
        BuyerShowDataItemStruct buyerShowDataItemStruct = (BuyerShowDataItemStruct) obj;
        return Intrinsics.areEqual(this.id, buyerShowDataItemStruct.id) && Intrinsics.areEqual(this.type, buyerShowDataItemStruct.type) && Intrinsics.areEqual(this.photoPoster, buyerShowDataItemStruct.photoPoster) && Intrinsics.areEqual(this.videoPoster, buyerShowDataItemStruct.videoPoster);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.type;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct = this.photoPoster;
        int iHashCode3 = (iHashCode2 + (promotionProductCommentPhotoStruct == null ? 0 : promotionProductCommentPhotoStruct.hashCode())) * 31;
        PromotionVideoInfo promotionVideoInfo = this.videoPoster;
        return iHashCode3 + (promotionVideoInfo != null ? promotionVideoInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyerShowDataItemStruct(id=");
        sb.append(this.id);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", photoPoster=");
        sb.append(this.photoPoster);
        sb.append(", videoPoster=");
        sb.append(this.videoPoster);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getId() {
        return this.id;
    }

    public final PromotionProductCommentPhotoStruct getPhotoPoster() {
        return this.photoPoster;
    }

    public final Integer getType() {
        return this.type;
    }

    public final PromotionVideoInfo getVideoPoster() {
        return this.videoPoster;
    }

    public BuyerShowDataItemStruct() {
        this(null, null, null, null);
    }

    public BuyerShowDataItemStruct(Long l, Integer num, PromotionProductCommentPhotoStruct promotionProductCommentPhotoStruct, PromotionVideoInfo promotionVideoInfo) {
        this.id = l;
        this.type = num;
        this.photoPoster = promotionProductCommentPhotoStruct;
        this.videoPoster = promotionVideoInfo;
    }
}
