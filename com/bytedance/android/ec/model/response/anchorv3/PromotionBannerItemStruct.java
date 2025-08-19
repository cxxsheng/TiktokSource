package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class PromotionBannerItemStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("content_color")
    public final String contentColor;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("left_distance")
    public final int leftMargin;

    @SerializedName("use")
    public final boolean use;

    public final String getContent() {
        return this.content;
    }

    public final String getContentColor() {
        return this.contentColor;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final int getLeftMargin() {
        return this.leftMargin;
    }

    public final boolean getUse() {
        return this.use;
    }
}
