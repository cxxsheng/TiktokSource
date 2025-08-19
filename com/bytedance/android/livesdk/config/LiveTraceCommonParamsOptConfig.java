package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LiveTraceCommonParamsOptConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("common_params_opt")
    public boolean LIZIZ;

    @SerializedName("common_params_time_limit_opt")
    public long LIZJ = 1000;

    @SerializedName("cookie_handler_opt")
    public boolean LIZLLL;

    @SerializedName("cookie_headers_opt")
    public boolean LJ;

    public final long getCommonParamsTimeLimitOpt() {
        return this.LIZJ;
    }

    public final boolean getCookieHandlerOpt() {
        return this.LIZLLL;
    }

    public final boolean getCookieHeadersOpt() {
        return this.LJ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }
}
