package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class OppoEchoSettingGuidePageUrl {

    @SerializedName("lynx_url")
    public final String LIZ = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/oppo_echo_setting_guide_page/template.js";

    @SerializedName("lynx_scheme")
    public final String LIZIZ = "sslocal://webcast_lynxview?mask_alpha=0&type=popup&gravity=bottom&hide_loading=0&show_error=1&radius=8&height_percent=73";

    public final String getLynxScheme() {
        return this.LIZIZ;
    }

    public final String getLynxUrl() {
        return this.LIZ;
    }
}
