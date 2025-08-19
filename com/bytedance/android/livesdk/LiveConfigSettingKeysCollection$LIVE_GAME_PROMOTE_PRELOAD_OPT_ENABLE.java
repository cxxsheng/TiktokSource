package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_game_promote_preload_opt_enable", "游戏联运判断是否优化判断逻辑", bool, bool);
    }
}
