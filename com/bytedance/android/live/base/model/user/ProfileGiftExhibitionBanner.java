package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileGiftExhibitionBanner {

    @SerializedName("achieved_gifts")
    public List<IImageModel> achievedGifts;

    @SerializedName("achieved_icon")
    public IImageModel achievedIcon;

    @SerializedName("grade_level")
    public int gradeLevel;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("level_up_animation")
    public IImageModel levelUpAnimation;

    @SerializedName("light_sweep_animation")
    public IImageModel lightSweepAnimation;

    @SerializedName("lighted_count")
    public int lightedCount;

    @SerializedName("text")
    public String text;

    @SerializedName("total_count")
    public int totalCount;

    @SerializedName("ui_config")
    public ProfileGiftExhibitionBannerUIConfig uiConfig;

    @SerializedName("universe_info")
    public ProfileGiftExhibitionBannerUniverseInfo universeInfo;

    public boolean isGroupAnchor() {
        ProfileGiftExhibitionBannerUniverseInfo profileGiftExhibitionBannerUniverseInfo = this.universeInfo;
        if (profileGiftExhibitionBannerUniverseInfo != null) {
            return profileGiftExhibitionBannerUniverseInfo.getValid();
        }
        return false;
    }
}
