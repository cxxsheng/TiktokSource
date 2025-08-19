package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class WindowHeaderInfo {

    @SerializedName("jump_guide_info")
    public ProfileText jumpGuideInfo;

    @SerializedName("reputation")
    public AuthorReputation reputation;

    @SerializedName("window_name")
    public String windowName;

    @SerializedName("window_url")
    public String windowUrl;

    public ProfileText getJumpGuideInfo() {
        return this.jumpGuideInfo;
    }

    public AuthorReputation getReputation() {
        return this.reputation;
    }

    public String getWindowName() {
        return this.windowName;
    }

    public String getWindowUrl() {
        return this.windowUrl;
    }
}
