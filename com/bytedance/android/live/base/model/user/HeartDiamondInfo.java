package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class HeartDiamondInfo {

    @SerializedName("heart_diamond_icon")
    public IImageModel heartDiamondIcon;

    @SerializedName("percent")
    public String heartPercent;

    @SerializedName("level")
    public int level;

    public IImageModel getHeartDiamondIcon() {
        return this.heartDiamondIcon;
    }

    public String getHeartPercent() {
        return this.heartPercent;
    }

    public int getLevel() {
        return this.level;
    }
}
