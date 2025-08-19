package com.bytedance.android.ec.model.response.anchorv3;

import X.C338840D9z;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionProductServiceStruct implements Serializable {
    public static final C338840D9z Companion = new Object() { // from class: X.0D9z
    };

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("hybrid_schema")
    public final String hybridSchema;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("service_type")
    public Integer serviceType;

    @SerializedName("top_show")
    public final boolean showOnTop;

    @SerializedName("small_icon")
    public final String smallIcon;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("subtitle_text_color")
    public final String subtitleTextColor;

    @SerializedName("tag")
    public final String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("url")
    public final String url;

    public final String getContent() {
        return this.content;
    }

    public final String getHybridSchema() {
        return this.hybridSchema;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Integer getServiceType() {
        return this.serviceType;
    }

    public final boolean getShowOnTop() {
        return this.showOnTop;
    }

    public final String getSmallIcon() {
        return this.smallIcon;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getSubtitleTextColor() {
        return this.subtitleTextColor;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setServiceType(Integer num) {
        this.serviceType = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
