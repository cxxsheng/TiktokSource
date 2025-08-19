package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionExclusiveStruct implements Serializable {

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("margin")
    public final Integer margin;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_color")
    public final String textColor;

    public final PromotionExclusiveStruct copy(String str, String str2, Integer num, ECUrlModel eCUrlModel) {
        return new PromotionExclusiveStruct(str, str2, num, eCUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionExclusiveStruct)) {
            return false;
        }
        PromotionExclusiveStruct promotionExclusiveStruct = (PromotionExclusiveStruct) obj;
        return Intrinsics.areEqual(this.text, promotionExclusiveStruct.text) && Intrinsics.areEqual(this.textColor, promotionExclusiveStruct.textColor) && Intrinsics.areEqual(this.margin, promotionExclusiveStruct.margin) && Intrinsics.areEqual(this.icon, promotionExclusiveStruct.icon);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.margin;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.icon;
        return iHashCode3 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionExclusiveStruct(text=");
        sb.append(this.text);
        sb.append(", textColor=");
        sb.append(this.textColor);
        sb.append(", margin=");
        sb.append(this.margin);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Integer getMargin() {
        return this.margin;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public PromotionExclusiveStruct() {
        this(null, null, null, null);
    }

    public PromotionExclusiveStruct(String str, String str2, Integer num, ECUrlModel eCUrlModel) {
        this.text = str;
        this.textColor = str2;
        this.margin = num;
        this.icon = eCUrlModel;
    }
}
