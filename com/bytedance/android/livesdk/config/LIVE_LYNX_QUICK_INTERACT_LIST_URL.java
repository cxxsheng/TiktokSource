package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_LYNX_QUICK_INTERACT_LIST_URL extends SSettingKey<String> {
    public static final LIVE_LYNX_QUICK_INTERACT_LIST_URL INSTANCE = new LIVE_LYNX_QUICK_INTERACT_LIST_URL();

    public LIVE_LYNX_QUICK_INTERACT_LIST_URL() {
        super("live_quick_thank_choose_panel_url", "快捷互动感谢面板lynx url", (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_douyin%2Fpages%2Flinkmic%2Fquickinteract%2Ftemplate.js%3FinitialProps%3D%5B%22linkmic%22%2C%22setting%3Alive_guest_teamfight_list_rule%22%5D&gravity=bottom&type=popup"), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_huoshan%2Fpages%2Flinkmic%2Fquickinteract%2Ftemplate.js%3FinitialProps%3D%5B%22linkmic%22%2C%22setting%3Alive_guest_teamfight_list_rule%22%5D&gravity=bottom&type=popup"), "", false);
    }
}
