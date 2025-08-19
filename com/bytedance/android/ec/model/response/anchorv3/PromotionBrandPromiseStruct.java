package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionBrandPromiseStruct implements Serializable {

    @SerializedName("arrow_color")
    public final String arrowColor;

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("divider_color")
    public final String dividerColor;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("icon_struct")
    public final ECUrlModel iconStruct;

    @SerializedName("name")
    public final String name;

    @SerializedName("shop_promise")
    public final String shopPromise;

    @SerializedName("shop_promise_text_color")
    public final String shopPromiseTextColor;

    @SerializedName("url")
    public final String url;

    public final PromotionBrandPromiseStruct copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, ECUrlModel eCUrlModel, String str8) {
        return new PromotionBrandPromiseStruct(str, str2, str3, str4, str5, str6, str7, eCUrlModel, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBrandPromiseStruct)) {
            return false;
        }
        PromotionBrandPromiseStruct promotionBrandPromiseStruct = (PromotionBrandPromiseStruct) obj;
        return Intrinsics.areEqual(this.name, promotionBrandPromiseStruct.name) && Intrinsics.areEqual(this.icon, promotionBrandPromiseStruct.icon) && Intrinsics.areEqual(this.shopPromise, promotionBrandPromiseStruct.shopPromise) && Intrinsics.areEqual(this.shopPromiseTextColor, promotionBrandPromiseStruct.shopPromiseTextColor) && Intrinsics.areEqual(this.backgroundColor, promotionBrandPromiseStruct.backgroundColor) && Intrinsics.areEqual(this.url, promotionBrandPromiseStruct.url) && Intrinsics.areEqual(this.arrowColor, promotionBrandPromiseStruct.arrowColor) && Intrinsics.areEqual(this.iconStruct, promotionBrandPromiseStruct.iconStruct) && Intrinsics.areEqual(this.dividerColor, promotionBrandPromiseStruct.dividerColor);
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopPromise;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shopPromiseTextColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.url;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.arrowColor;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.iconStruct;
        int iHashCode8 = (iHashCode7 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str8 = this.dividerColor;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBrandPromiseStruct(name=");
        sb.append(this.name);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", shopPromise=");
        sb.append(this.shopPromise);
        sb.append(", shopPromiseTextColor=");
        sb.append(this.shopPromiseTextColor);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", arrowColor=");
        sb.append(this.arrowColor);
        sb.append(", iconStruct=");
        sb.append(this.iconStruct);
        sb.append(", dividerColor=");
        sb.append(this.dividerColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArrowColor() {
        return this.arrowColor;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getDividerColor() {
        return this.dividerColor;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final ECUrlModel getIconStruct() {
        return this.iconStruct;
    }

    public final String getName() {
        return this.name;
    }

    public final String getShopPromise() {
        return this.shopPromise;
    }

    public final String getShopPromiseTextColor() {
        return this.shopPromiseTextColor;
    }

    public final String getUrl() {
        return this.url;
    }

    public PromotionBrandPromiseStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public PromotionBrandPromiseStruct(String str, String str2, String str3, String str4, String str5, String str6, String str7, ECUrlModel eCUrlModel, String str8) {
        this.name = str;
        this.icon = str2;
        this.shopPromise = str3;
        this.shopPromiseTextColor = str4;
        this.backgroundColor = str5;
        this.url = str6;
        this.arrowColor = str7;
        this.iconStruct = eCUrlModel;
        this.dividerColor = str8;
    }
}
