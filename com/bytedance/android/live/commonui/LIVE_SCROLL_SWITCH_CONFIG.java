package com.bytedance.android.live.commonui;

import X.C918980Zuf;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes16.dex */
public final class LIVE_SCROLL_SWITCH_CONFIG extends SettingKey<C918980Zuf> {
    public static final LIVE_SCROLL_SWITCH_CONFIG INSTANCE;

    static {
        LIVE_SCROLL_SWITCH_CONFIG live_scroll_switch_config = new LIVE_SCROLL_SWITCH_CONFIG();
        INSTANCE = live_scroll_switch_config;
        live_scroll_switch_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_SCROLL_SWITCH_CONFIG() {
        super("live_scroll_switch_item", "直播内流滑动期间切换画面调优", new C918980Zuf(), new C918980Zuf());
    }
}
