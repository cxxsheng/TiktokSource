package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST extends SettingKey<Boolean> {
    public static final LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST INSTANCE = new LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MULTI_LINK_GAME_DYNAMIC_WINDOW_ENABLE_SHOW_DEFAULT_GUEST() {
        Boolean bool = Boolean.TRUE;
        super("live_multilink_game_dynamic_window_enable_show_default_guest", "多人场景弹幕玩法布局麦位缩起状态下，观众是否显示默认兜底最高优先级嘉宾", bool, bool);
    }
}
