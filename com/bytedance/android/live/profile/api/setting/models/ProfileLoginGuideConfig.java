package com.bytedance.android.live.profile.api.setting.models;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileLoginGuideConfig {

    @SerializedName("from_follow")
    public String fromFollow;

    @SerializedName("image_url_from_follow")
    public String imageUrlFromFollow;

    public String getFromFollow() {
        return this.fromFollow;
    }

    public String getImageUrlFromFollow() {
        return this.imageUrlFromFollow;
    }

    public void setFromFollow(String str) {
        this.fromFollow = str;
    }

    public void setImageUrlFromFollow(String str) {
        this.imageUrlFromFollow = str;
    }
}
