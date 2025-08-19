package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileGiftExhibitionBannerUIConfig {

    @SerializedName("background_icon")
    public IImageModel backgroundIcon;

    @SerializedName("border_color")
    public String borderColor;

    @SerializedName("gradient_color")
    public List<String> gradientColor;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("text_color_v3")
    public String textColorV3;

    @SerializedName("title_color_v3")
    public String titleColorV3;
}
