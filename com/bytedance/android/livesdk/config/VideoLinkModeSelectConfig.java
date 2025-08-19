package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes52.dex */
public final class VideoLinkModeSelectConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("mode_select_start_url")
    public Map<String, String> LIZIZ = MapsKt__MapsKt.emptyMap();

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final Map<String, String> getModeSelectUrlConfig() {
        return this.LIZIZ;
    }
}
