package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes13.dex */
public final class LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED INSTANCE = new LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED();

    public LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_ENDBALED() {
        super("live_game_promote_preload_enter_card", "游戏联运是否启用接口预加载", Boolean.FALSE, Boolean.TRUE);
    }
}
