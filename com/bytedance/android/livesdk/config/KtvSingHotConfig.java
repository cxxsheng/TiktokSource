package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class KtvSingHotConfig {

    @SerializedName("audience_enabled")
    public boolean LIZ;

    @SerializedName("audience_not_hit_enabled")
    public boolean LIZIZ;

    @SerializedName("anchor_enabled")
    public boolean LIZJ;

    @SerializedName("week_schema")
    public String LIZLLL = "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=450&load_taro=0&url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_native_lynx_douyin%2Fpages%2Fktv%2Fweek%2Ftemplate.js";

    @SerializedName("single_schema")
    public String LJ = "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=450&load_taro=0&url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_native_lynx_douyin%2Fpages%2Fktv%2Fsingle%2Ftemplate.js";

    @SerializedName("hot_icon_webp_url")
    public String LJFF;

    public final String getSingleSchema() {
        return this.LJ;
    }

    public KtvSingHotConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/fire_lv3.webp");
        this.LJFF = StringBuilderCache.release(sb);
    }
}
