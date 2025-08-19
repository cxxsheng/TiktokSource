package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ProfileSetting {

    @SerializedName("show_setting")
    public long showSetting;

    @SerializedName("style_template")
    public List<ProfileStyleTemplate> styleTemplates;

    public long getShowSetting() {
        return this.showSetting;
    }

    public List<ProfileStyleTemplate> getStyleTemplates() {
        return this.styleTemplates;
    }
}
