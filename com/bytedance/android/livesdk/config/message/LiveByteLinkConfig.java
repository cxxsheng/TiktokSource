package com.bytedance.android.livesdk.config.message;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class LiveByteLinkConfig {

    @SerializedName("enable_bytelink")
    public final boolean LIZ;

    @SerializedName("enable_http_fetch_during_ws_connecting")
    public final boolean LIZJ;

    @SerializedName("enable_direct_http_update_publisher_on_ws_disconnected")
    public final boolean LIZLLL;

    @SerializedName("server_limit_max_fetch_interval_ms")
    public final long LIZIZ = 80000;

    @SerializedName("enable_direct_connect_ws_on_ws_disconnected")
    public final boolean LJ = true;

    @SerializedName("enable_delay_connect_ws_on_ws_disconnected")
    public final boolean LJFF = true;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean getEnableBytelink() {
        return this.LIZ;
    }
}
