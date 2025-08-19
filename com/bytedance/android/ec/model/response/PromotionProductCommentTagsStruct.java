package com.bytedance.android.ec.model.response;

import X.C15WV;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionProductCommentTagsStruct implements Serializable {
    public static final C15WV Companion = new Object() { // from class: X.15WV
    };

    @SerializedName("tag_icon")
    public final ECUrlModel tagIcon;

    @SerializedName("tag_text")
    public final String tagText;

    @SerializedName("tag_type")
    public final String tagType;

    public final PromotionProductCommentTagsStruct copy(String str, String str2, ECUrlModel eCUrlModel) {
        return new PromotionProductCommentTagsStruct(str, str2, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductCommentTagsStruct)) {
            return false;
        }
        PromotionProductCommentTagsStruct promotionProductCommentTagsStruct = (PromotionProductCommentTagsStruct) obj;
        return Intrinsics.areEqual(this.tagType, promotionProductCommentTagsStruct.tagType) && Intrinsics.areEqual(this.tagText, promotionProductCommentTagsStruct.tagText) && Intrinsics.areEqual(this.tagIcon, promotionProductCommentTagsStruct.tagIcon);
    }

    public int hashCode() {
        String str = this.tagType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tagText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.tagIcon;
        return iHashCode2 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionProductCommentTagsStruct(tagType=");
        sb.append(this.tagType);
        sb.append(", tagText=");
        sb.append(this.tagText);
        sb.append(", tagIcon=");
        sb.append(this.tagIcon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getTagIcon() {
        return this.tagIcon;
    }

    public final String getTagText() {
        return this.tagText;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public PromotionProductCommentTagsStruct() {
        this(null, null, null);
    }

    public PromotionProductCommentTagsStruct(String str, String str2, ECUrlModel eCUrlModel) {
        this.tagType = str;
        this.tagText = str2;
        this.tagIcon = eCUrlModel;
    }
}
