package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileStyleParams {
    public static long ECOM = 1;
    public static long GROUP_LIVE = 4;
    public static long HONOUR = 0;
    public static long LOCAL_LIFE = 3;

    @SerializedName("profile_head_height")
    public long profileDynamicSpaceHeight;

    @SerializedName("profile_style")
    public long profileStyle;

    @SerializedName("profile_style_smart_switch")
    public long profileStyleSmartSwitch;

    public long getProfileDynamicSpaceHeight() {
        return this.profileDynamicSpaceHeight;
    }

    public long getProfileStyle() {
        return this.profileStyle;
    }

    public boolean isSmartSwitch() {
        if (this.profileStyleSmartSwitch == 1) {
            return true;
        }
        return false;
    }
}
