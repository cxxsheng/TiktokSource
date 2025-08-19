package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class KtvSingRankConfig {

    @SerializedName("rank_type")
    public int LIZIZ;

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("realtime_schema")
    public String LIZJ = "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=450&load_taro=0&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Fktv%2Fdaily%2Ftemplate.js";

    @SerializedName("singing_rank_schema")
    public String LIZLLL = "sslocal://webcast_lynxview?url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Flive%2Fwebcast_native_lynx_douyin%2Fpages%2Faudiencelist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_audience_list_combine_config%253Alive_audience_list_combine_style%253Alive_anchor_perception_of_fans_badge_enable%253Alive_audience_list_new_rights_config%253Alive_enable_visibility_scope_share%253Alive_anchor_local_badge_enable%2522%255D%26defaultTab%3Dweekrank%26source%3Dsong_rank&load_taro=0&gravity=bottom&type=popup&lynx_thread=2&window_floating=0&height=450&landscape_custom_width=1&abandon_coordinate=1&enable_lynx_bg=1";

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final int getRankType() {
        return this.LIZIZ;
    }

    public final String getRealtimeSchema() {
        return this.LIZJ;
    }

    public final String getSingingRankSchema() {
        return this.LIZLLL;
    }
}
