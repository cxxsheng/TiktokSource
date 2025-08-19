package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class HonorWallBg {

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("color_end")
    public String colorEnd;

    @SerializedName("color_start")
    public String colorStart;

    @SerializedName("icon")
    public IImageModel icon;

    public String getBorderColor() {
        return this.borderColor;
    }

    public String getColorEnd() {
        return this.colorEnd;
    }

    public String getColorStart() {
        return this.colorStart;
    }

    public IImageModel getIcon() {
        return this.icon;
    }
}
