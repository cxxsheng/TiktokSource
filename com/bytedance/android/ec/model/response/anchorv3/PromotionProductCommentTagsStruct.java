package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductCommentTagsStruct implements Serializable {

    @SerializedName("tag_text")
    public final String tagText;

    @SerializedName("tag_type")
    public final String tagType;

    public final PromotionProductCommentTagsStruct copy(String str, String str2) {
        return new PromotionProductCommentTagsStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentTagsStruct)) {
            return false;
        }
        PromotionProductCommentTagsStruct promotionProductCommentTagsStruct = (PromotionProductCommentTagsStruct) obj;
        return Intrinsics.areEqual(this.tagType, promotionProductCommentTagsStruct.tagType) && Intrinsics.areEqual(this.tagText, promotionProductCommentTagsStruct.tagText);
    }

    public int hashCode() {
        String str = this.tagType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductCommentTagsStruct(tagType=");
        sb.append(this.tagType);
        sb.append(", tagText=");
        sb.append(this.tagText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public PromotionProductCommentTagsStruct() {
        this(null, null);
    }

    public PromotionProductCommentTagsStruct(String str, String str2) {
        this.tagType = str;
        this.tagText = str2;
    }
}
