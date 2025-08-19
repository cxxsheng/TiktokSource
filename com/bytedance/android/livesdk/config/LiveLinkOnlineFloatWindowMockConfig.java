package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveLinkOnlineFloatWindowMockConfig {

    @SerializedName("check_audience_linkers_exception")
    public boolean LIZ;

    @SerializedName("im_connect_exception")
    public boolean LIZIZ;

    @SerializedName("rts_connect_exception")
    public boolean LIZJ;

    @SerializedName("reset_linker_state_exception")
    public boolean LIZLLL;

    public final boolean mockCheckAudienceLinkersException() {
        return false;
    }

    public final boolean mockIMException() {
        return false;
    }

    public final boolean mockResetLinkerStateException() {
        return false;
    }

    public final boolean mockRtsConnectException() {
        return false;
    }
}
