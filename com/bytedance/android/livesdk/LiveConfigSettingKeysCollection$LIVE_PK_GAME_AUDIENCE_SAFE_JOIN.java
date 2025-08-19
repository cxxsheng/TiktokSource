package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_PK_GAME_AUDIENCE_SAFE_JOIN extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_PK_GAME_AUDIENCE_SAFE_JOIN INSTANCE = new LiveConfigSettingKeysCollection$LIVE_PK_GAME_AUDIENCE_SAFE_JOIN();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_PK_GAME_AUDIENCE_SAFE_JOIN() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_game_audience_safe_join", "Pk游戏嘉宾上麦兜底处理", bool, bool);
    }
}
