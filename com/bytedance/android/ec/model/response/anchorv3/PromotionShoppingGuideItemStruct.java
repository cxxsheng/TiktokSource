package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionShoppingGuideItemStruct implements Serializable {

    @SerializedName("attr_id")
    public final String attrId;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("name")
    public final String name;

    @SerializedName("value")
    public final String value;

    public final PromotionShoppingGuideItemStruct copy(String str, String str2, String str3, String str4) {
        return new PromotionShoppingGuideItemStruct(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionShoppingGuideItemStruct)) {
            return false;
        }
        PromotionShoppingGuideItemStruct promotionShoppingGuideItemStruct = (PromotionShoppingGuideItemStruct) obj;
        return Intrinsics.areEqual(this.name, promotionShoppingGuideItemStruct.name) && Intrinsics.areEqual(this.value, promotionShoppingGuideItemStruct.value) && Intrinsics.areEqual(this.icon, promotionShoppingGuideItemStruct.icon) && Intrinsics.areEqual(this.attrId, promotionShoppingGuideItemStruct.attrId);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.value;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.attrId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionShoppingGuideItemStruct(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", attrId=");
        sb.append(this.attrId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAttrId() {
        return this.attrId;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getValue() {
        return this.value;
    }

    public PromotionShoppingGuideItemStruct() {
        this(null, null, null, null);
    }

    public PromotionShoppingGuideItemStruct(String str, String str2, String str3, String str4) {
        this.name = str;
        this.value = str2;
        this.icon = str3;
        this.attrId = str4;
    }
}
