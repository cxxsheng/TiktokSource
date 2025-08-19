package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_PLAYER_SEI_JSON_OPTIMIZE extends SettingKey<Boolean> {
    public static final LIVE_PLAYER_SEI_JSON_OPTIMIZE INSTANCE = new LIVE_PLAYER_SEI_JSON_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PLAYER_SEI_JSON_OPTIMIZE() {
        Boolean bool = Boolean.FALSE;
        super("live_player_sei_json_optimize", "播放器Sei解析JSON优化", bool, bool);
    }
}
