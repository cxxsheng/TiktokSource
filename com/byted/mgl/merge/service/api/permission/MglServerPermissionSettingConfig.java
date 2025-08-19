package com.byted.mgl.merge.service.api.permission;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public final class MglServerPermissionSettingConfig {

    @SerializedName("need_separate_line")
    public boolean isLongSubTitle;

    @SerializedName("setting_subtitle")
    public String subTitle;

    @SerializedName("setting_title")
    public String title;

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isLongSubTitle() {
        return this.isLongSubTitle;
    }

    public final boolean isSingleGroup() {
        return !TextUtils.isEmpty(this.subTitle);
    }

    public final void setLongSubTitle(boolean z) {
        this.isLongSubTitle = z;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
