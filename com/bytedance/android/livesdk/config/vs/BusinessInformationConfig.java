package com.bytedance.android.livesdk.config.vs;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class BusinessInformationConfig {

    @SerializedName("enable_business_barrage")
    public boolean LIZ = true;

    @SerializedName("enable_screen_bar")
    public boolean LIZIZ = true;

    @SerializedName("business_discard_duration")
    public int LIZJ = 10;

    @SerializedName("enable_show_count_control")
    public boolean LIZLLL = true;

    public final int getBusinessDiscardDuration() {
        return this.LIZJ;
    }

    public final boolean getEnableBusinessBarrage() {
        return this.LIZ;
    }

    public final boolean getEnableScreenBar() {
        return this.LIZIZ;
    }

    public final boolean getEnableShowCountControl() {
        return this.LIZLLL;
    }
}
