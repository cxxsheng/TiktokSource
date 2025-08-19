package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveRealTimeChorusConfig {

    @SerializedName("real_time_chorus_midi_rank_list")
    public LynxPageConfig LIZ;

    @SerializedName("real_time_chorus_education_page")
    public LynxPageConfig LIZIZ;

    @SerializedName("live_real_time_chorus_rank_list")
    public LynxPageConfig LIZJ;

    @SerializedName("live_real_time_chorus_setting")
    public LynxPageConfig LIZLLL;

    @SerializedName("live_real_time_chorus_tuning_panel")
    public LynxPageConfig LJ;

    public final LynxPageConfig LIZ() {
        return this.LIZLLL;
    }

    public final LynxPageConfig LIZIZ() {
        return this.LJ;
    }

    public final LynxPageConfig getRealTimeChorusEducationPage() {
        return this.LIZIZ;
    }

    public final LynxPageConfig getRealTimeChorusRankList() {
        return this.LIZ;
    }

    public LiveRealTimeChorusConfig() {
        LynxPageConfig lynxPageConfig = new LynxPageConfig("", "");
        lynxPageConfig.LIZIZ("sslocal://webcast_lynxview?type=popup&gravity=bottom&type=popup&rate_height=480&height_percent=64&horizontal_height_percent=64&width_percent=100&horizontal_width_percent=100&url=");
        lynxPageConfig.LIZJ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/realtimechorus_rank_list/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D");
        this.LIZ = lynxPageConfig;
        LynxPageConfig lynxPageConfig2 = new LynxPageConfig("", "");
        lynxPageConfig2.LIZIZ("sslocal://webcast_lynxview?type=popup&rate_height=429&mask_alpha=0.38&gravity=bottom&type=popup&height=429&width_percent=100&horizontal_width_percent=100&url=");
        lynxPageConfig2.LIZJ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/realtimechorus_education_page/template.js?initialProps%3D%5B%22current_room%22%2C%22current_user%22%2C%22linkmic%22%2C%22setting%3Alive_real_time_chorus_max_user_count%22%5D");
        this.LIZIZ = lynxPageConfig2;
        LynxPageConfig lynxPageConfig3 = new LynxPageConfig("", "");
        lynxPageConfig3.LIZIZ("sslocal://webcast_lynxview?type=popup&rate_height=480&gravity=bottom&height_percent=64&horizontal_height_percent=64&width_percent=100&horizontal_width_percent=100&url=");
        lynxPageConfig3.LIZJ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/live_realtimechorus_rank_list/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D");
        this.LIZJ = lynxPageConfig3;
        LynxPageConfig lynxPageConfig4 = new LynxPageConfig("", "");
        lynxPageConfig4.LIZIZ("sslocal://webcast_lynxview?type=popup&rate_height=480&gravity=bottom&height_percent=64&horizontal_height_percent=64&width_percent=100&android_soft_input_mode=48&horizontal_width_percent=100&url=");
        lynxPageConfig4.LIZJ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/chorus_setting/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D");
        this.LIZLLL = lynxPageConfig4;
        LynxPageConfig lynxPageConfig5 = new LynxPageConfig("", "");
        lynxPageConfig5.LIZIZ("sslocal://webcast_lynxview?rate_height=500&type=popup&gravity=bottom&width_percent=100&android_soft_input_mode=48&horizontal_width_percent=100&url=");
        lynxPageConfig5.LIZJ("https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/real_time_chorus_lynx_douyin/pages/tuning_panel_page/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D&business_type=livelinkmic&business_group=livelinkmic");
        this.LJ = lynxPageConfig5;
    }
}
