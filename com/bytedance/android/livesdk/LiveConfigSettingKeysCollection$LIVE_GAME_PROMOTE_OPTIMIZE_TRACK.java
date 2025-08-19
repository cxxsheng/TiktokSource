package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes.dex */
public final class LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_OPTIMIZE_TRACK extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_OPTIMIZE_TRACK INSTANCE = new LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_OPTIMIZE_TRACK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_OPTIMIZE_TRACK() {
        Boolean bool = Boolean.TRUE;
        super("live_game_promote_optimize_track", "优化Lynx埋点开关", bool, bool);
    }
}
