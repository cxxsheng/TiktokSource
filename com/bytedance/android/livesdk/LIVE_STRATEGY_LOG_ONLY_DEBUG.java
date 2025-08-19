package com.bytedance.android.livesdk;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_STRATEGY_LOG_ONLY_DEBUG extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_LOG_ONLY_DEBUG INSTANCE = new LIVE_STRATEGY_LOG_ONLY_DEBUG();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_STRATEGY_LOG_ONLY_DEBUG() {
        Boolean bool = Boolean.FALSE;
        super("live_strategy_log_only_debug", "策略日志仅在debug打开", bool, bool);
    }
}
