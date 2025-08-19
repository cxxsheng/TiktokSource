package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.MultiLinkLynxEffectEntrance;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_LINK_AMAZ_EFFECT_DEBUG extends SSettingKey<MultiLinkLynxEffectEntrance> {
    public static final LIVE_MULTI_LINK_AMAZ_EFFECT_DEBUG INSTANCE = new LIVE_MULTI_LINK_AMAZ_EFFECT_DEBUG();

    public LIVE_MULTI_LINK_AMAZ_EFFECT_DEBUG() {
        super("live_multi_link_amaz_effect_debug", "多人特效Lynx Amaz debug链接配置页面", new MultiLinkLynxEffectEntrance(false, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/common_effect_lynx_douyin/pages/multilink_effect/template.js", "sslocal://webcast_lynxview?enable_dynamic_v8=1&enable_canvas=1&type=popup&gravity=bottom&width_percent=100&height_percent=100&open_animate=0&enable_canvas_optimize=1&enable_latch=1"), new MultiLinkLynxEffectEntrance(false, "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/common_effect_lynx_douyin/pages/multilink_effect/template.js", "sslocal://webcast_lynxview?enable_dynamic_v8=1&enable_canvas=1&type=popup&gravity=bottom&width_percent=100&height_percent=100&open_animate=0&enable_canvas_optimize=1&enable_latch=1"));
    }
}
