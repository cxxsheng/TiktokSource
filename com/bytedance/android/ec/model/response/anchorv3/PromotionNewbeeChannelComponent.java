package com.bytedance.android.ec.model.response.anchorv3;

import X.C340460DGf;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionNewbeeChannelComponent implements Serializable {
    public static final C340460DGf Companion = new Object() { // from class: X.0DGf
    };

    @SerializedName("bg_pic")
    public final ECUrlModel backgroundImage;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("desc_color")
    public final String descColor;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("location")
    public final int location;

    @SerializedName("url")
    public final String url;

    public final PromotionNewbeeChannelComponent copy(String str, ECUrlModel eCUrlModel, String str2, String str3, ECUrlModel eCUrlModel2, int i) {
        return new PromotionNewbeeChannelComponent(str, eCUrlModel, str2, str3, eCUrlModel2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionNewbeeChannelComponent)) {
            return false;
        }
        PromotionNewbeeChannelComponent promotionNewbeeChannelComponent = (PromotionNewbeeChannelComponent) obj;
        return Intrinsics.areEqual(this.url, promotionNewbeeChannelComponent.url) && Intrinsics.areEqual(this.icon, promotionNewbeeChannelComponent.icon) && Intrinsics.areEqual(this.desc, promotionNewbeeChannelComponent.desc) && Intrinsics.areEqual(this.descColor, promotionNewbeeChannelComponent.descColor) && Intrinsics.areEqual(this.backgroundImage, promotionNewbeeChannelComponent.backgroundImage) && this.location == promotionNewbeeChannelComponent.location;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descColor;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.backgroundImage;
        return ((iHashCode4 + (eCUrlModel2 != null ? eCUrlModel2.hashCode() : 0)) * 31) + this.location;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionNewbeeChannelComponent(url=");
        sb.append(this.url);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", descColor=");
        sb.append(this.descColor);
        sb.append(", backgroundImage=");
        sb.append(this.backgroundImage);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescColor() {
        return this.descColor;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final int getLocation() {
        return this.location;
    }

    public final String getUrl() {
        return this.url;
    }

    public PromotionNewbeeChannelComponent() {
        this(null, null, null, null, null, 0);
    }

    public PromotionNewbeeChannelComponent(String str, ECUrlModel eCUrlModel, String str2, String str3, ECUrlModel eCUrlModel2, int i) {
        this.url = str;
        this.icon = eCUrlModel;
        this.desc = str2;
        this.descColor = str3;
        this.backgroundImage = eCUrlModel2;
        this.location = i;
    }
}
