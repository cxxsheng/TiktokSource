package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PromotionBottomButtonStruct implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName("text")
    public final String text;

    public final PromotionBottomButtonStruct copy(String str, String str2) {
        return new PromotionBottomButtonStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBottomButtonStruct)) {
            return false;
        }
        PromotionBottomButtonStruct promotionBottomButtonStruct = (PromotionBottomButtonStruct) obj;
        return Intrinsics.areEqual(this.text, promotionBottomButtonStruct.text) && Intrinsics.areEqual(this.schema, promotionBottomButtonStruct.schema);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBottomButtonStruct(text=");
        sb.append(this.text);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public PromotionBottomButtonStruct() {
        this(null, null);
    }

    public PromotionBottomButtonStruct(String str, String str2) {
        this.text = str;
        this.schema = str2;
    }
}
