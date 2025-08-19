package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes27.dex */
public final class LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL INSTANCE = new LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_MERGE_INPUT_PANEL() {
        Boolean bool = Boolean.TRUE;
        super("live_comment_panel_v3_full", "V3输入面板融合开关", bool, bool);
    }
}
