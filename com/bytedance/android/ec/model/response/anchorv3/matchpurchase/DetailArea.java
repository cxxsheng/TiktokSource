package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DetailArea implements Serializable {

    @SerializedName("direction")
    public final String direction;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("sub_text")
    public final String subText;

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final DetailArea copy(String str, ECUrlModel eCUrlModel, String str2, String str3, String str4, String str5) {
        return new DetailArea(str, eCUrlModel, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetailArea)) {
            return false;
        }
        DetailArea detailArea = (DetailArea) obj;
        return Intrinsics.areEqual(this.direction, detailArea.direction) && Intrinsics.areEqual(this.icon, detailArea.icon) && Intrinsics.areEqual(this.text, detailArea.text) && Intrinsics.areEqual(this.subText, detailArea.subText) && Intrinsics.areEqual(this.productId, detailArea.productId) && Intrinsics.areEqual(this.url, detailArea.url);
    }

    public int hashCode() {
        String str = this.direction;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.url;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailArea(direction=");
        sb.append(this.direction);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", subText=");
        sb.append(this.subText);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDirection() {
        return this.direction;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSubText() {
        return this.subText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public DetailArea() {
        this(null, null, null, null, null, null);
    }

    public DetailArea(String str, ECUrlModel eCUrlModel, String str2, String str3, String str4, String str5) {
        this.direction = str;
        this.icon = eCUrlModel;
        this.text = str2;
        this.subText = str3;
        this.productId = str4;
        this.url = str5;
    }
}
