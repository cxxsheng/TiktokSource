package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes27.dex */
public final class LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_PAD_KEYBOARD_V3_OPTIMIZE() {
        Boolean bool = Boolean.TRUE;
        super("live_pad_keyboard_v3_optimize", "pad上V3输入面板融合的兜底开关", bool, bool);
    }
}
