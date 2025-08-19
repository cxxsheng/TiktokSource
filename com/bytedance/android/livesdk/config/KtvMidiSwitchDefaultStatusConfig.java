package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class KtvMidiSwitchDefaultStatusConfig {

    @SerializedName("anchor")
    public int LIZ;

    @SerializedName("audience")
    public int LIZIZ = 1;

    public final int getAnchorStatus() {
        return this.LIZ;
    }

    public final int getAudienceStatus() {
        return this.LIZIZ;
    }
}
