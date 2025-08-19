package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionEntranceStruct implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName("title_color")
    public final String titleColor;

    @SerializedName("title_content")
    public final String titleContent;

    public final PromotionEntranceStruct copy(String str, String str2, String str3) {
        return new PromotionEntranceStruct(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionEntranceStruct)) {
            return false;
        }
        PromotionEntranceStruct promotionEntranceStruct = (PromotionEntranceStruct) obj;
        return Intrinsics.areEqual(this.titleContent, promotionEntranceStruct.titleContent) && Intrinsics.areEqual(this.titleColor, promotionEntranceStruct.titleColor) && Intrinsics.areEqual(this.schema, promotionEntranceStruct.schema);
    }

    public int hashCode() {
        String str = this.titleContent;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionEntranceStruct(titleContent=");
        sb.append(this.titleContent);
        sb.append(", titleColor=");
        sb.append(this.titleColor);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final String getTitleContent() {
        return this.titleContent;
    }

    public PromotionEntranceStruct() {
        this(null, null, null);
    }

    public PromotionEntranceStruct(String str, String str2, String str3) {
        this.titleContent = str;
        this.titleColor = str2;
        this.schema = str3;
    }
}
