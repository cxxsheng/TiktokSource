package com.bytedance.android.livesdk.config.setting;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes25.dex */
public final class LiveWRDSConfig {

    @SerializedName("hb_key_count_limit")
    public int LIZ = 20;

    @SerializedName("hb_key_whitelist")
    public List<String> LIZIZ = new ArrayList();

    public final int getHeartbeatKeyCountLimit() {
        return this.LIZ;
    }

    public final List<String> getHeartbeatKeyWhiteList() {
        return this.LIZIZ;
    }
}
