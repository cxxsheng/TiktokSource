package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes25.dex */
public final class LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE extends SettingKey<Boolean> {
    public static final LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE INSTANCE = new LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_comment_jsb_log_enable", "comment jsb 是否允许发送统计埋点", bool, bool);
    }
}
