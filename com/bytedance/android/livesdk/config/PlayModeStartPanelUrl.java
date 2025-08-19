package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class PlayModeStartPanelUrl {

    @SerializedName("lynx_url")
    public final String LIZ = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_play_mode_douyin/pages/playmode_select/template.js";

    @SerializedName("lynx_scheme")
    public final String LIZIZ = "sslocal://webcast_lynxview?type=popup&gravity=bottom&hide_loading=0&show_error=1&radius=12&height=484&web_bg_color=%23FFFFFF&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&loader_name=forest";

    public final String getLynxScheme() {
        return this.LIZIZ;
    }

    public final String getLynxUrl() {
        return this.LIZ;
    }
}
