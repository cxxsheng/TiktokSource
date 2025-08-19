package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class MultiLinkGiftImproveConfig {

    @SerializedName("use_local_script")
    public boolean LIZIZ;

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("playmode_anim_all_enable")
    public boolean LIZJ = true;

    @SerializedName("fix_micseat_change")
    public boolean LIZLLL = true;

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getFixMicseatChange() {
        return this.LIZLLL;
    }

    public final boolean getPlayModeAnimEnable() {
        return this.LIZJ;
    }

    public final boolean getUseLocalScript() {
        return this.LIZIZ;
    }
}
