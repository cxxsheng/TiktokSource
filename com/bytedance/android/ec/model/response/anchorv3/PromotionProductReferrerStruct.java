package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductReferrerStruct implements Serializable {

    @SerializedName("author_avatar")
    public final ECUrlModel authorAvatar;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("author_name")
    public final String authorName;

    public final PromotionProductReferrerStruct copy(String str, String str2, ECUrlModel eCUrlModel) {
        return new PromotionProductReferrerStruct(str, str2, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductReferrerStruct)) {
            return false;
        }
        PromotionProductReferrerStruct promotionProductReferrerStruct = (PromotionProductReferrerStruct) obj;
        return Intrinsics.areEqual(this.authorId, promotionProductReferrerStruct.authorId) && Intrinsics.areEqual(this.authorName, promotionProductReferrerStruct.authorName) && Intrinsics.areEqual(this.authorAvatar, promotionProductReferrerStruct.authorAvatar);
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.authorAvatar;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductReferrerStruct(authorId=");
        sb.append(this.authorId);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(", authorAvatar=");
        sb.append(this.authorAvatar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getAuthorAvatar() {
        return this.authorAvatar;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public PromotionProductReferrerStruct() {
        this(null, null, null);
    }

    public PromotionProductReferrerStruct(String str, String str2, ECUrlModel eCUrlModel) {
        this.authorId = str;
        this.authorName = str2;
        this.authorAvatar = eCUrlModel;
    }
}
