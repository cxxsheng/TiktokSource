package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PromotionMarketFloor implements Serializable {

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("image")
    public ECUrlModel image;

    @SerializedName("name")
    public String name;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("tma_url")
    public String tma_url;

    @SerializedName("url")
    public String url;

    public final PromotionMarketFloor copy(String str, String str2, String str3, String str4, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2) {
        return new PromotionMarketFloor(str, str2, str3, str4, eCUrlModel, eCUrlModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionMarketFloor)) {
            return false;
        }
        PromotionMarketFloor promotionMarketFloor = (PromotionMarketFloor) obj;
        return Intrinsics.areEqual(this.title, promotionMarketFloor.title) && Intrinsics.areEqual(this.name, promotionMarketFloor.name) && Intrinsics.areEqual(this.url, promotionMarketFloor.url) && Intrinsics.areEqual(this.tma_url, promotionMarketFloor.tma_url) && Intrinsics.areEqual(this.icon, promotionMarketFloor.icon) && Intrinsics.areEqual(this.image, promotionMarketFloor.image);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tma_url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode5 = (iHashCode4 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.image;
        return iHashCode5 + (eCUrlModel2 != null ? eCUrlModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionMarketFloor(title=");
        sb.append(this.title);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", tma_url=");
        sb.append(this.tma_url);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final ECUrlModel getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTma_url() {
        return this.tma_url;
    }

    public final String getUrl() {
        return this.url;
    }

    public PromotionMarketFloor() {
        this("", "", "", "", null, null);
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setImage(ECUrlModel eCUrlModel) {
        this.image = eCUrlModel;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTma_url(String str) {
        this.tma_url = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public PromotionMarketFloor(String str, String str2, String str3, String str4, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2) {
        this.title = str;
        this.name = str2;
        this.url = str3;
        this.tma_url = str4;
        this.icon = eCUrlModel;
        this.image = eCUrlModel2;
    }
}
