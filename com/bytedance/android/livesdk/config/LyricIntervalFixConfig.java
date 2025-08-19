package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes8.dex */
public final class LyricIntervalFixConfig {

    @SerializedName("enable")
    public final boolean LIZ = true;

    @SerializedName("reviseThresHoldDown")
    public final int LIZIZ = -2000;

    @SerializedName("reviseThresHoldUp")
    public final int LIZJ = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    public final boolean getEnable() {
        return this.LIZ;
    }
}
