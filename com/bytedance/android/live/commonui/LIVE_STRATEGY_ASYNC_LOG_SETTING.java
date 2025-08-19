package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_ASYNC_LOG_SETTING extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_ASYNC_LOG_SETTING INSTANCE = new LIVE_STRATEGY_ASYNC_LOG_SETTING();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_STRATEGY_ASYNC_LOG_SETTING() {
        Boolean bool = Boolean.FALSE;
        super("live_strategy_async_log_setting", "策略SDK发送异步log", bool, bool);
    }
}
