package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_PLAYER_LAYOUT_OPT_V1 extends SettingKey<Boolean> {
    public static final LIVE_PLAYER_LAYOUT_OPT_V1 INSTANCE = new LIVE_PLAYER_LAYOUT_OPT_V1();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PLAYER_LAYOUT_OPT_V1() {
        Boolean bool = Boolean.FALSE;
        super("live_player_layout_opt_v1", "播放器布局逻辑优化", bool, bool);
    }
}
