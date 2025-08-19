package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_STRATEGY_UPDATE_REPORT_ENABLE extends SettingKey<Boolean> {
    public static final LIVE_STRATEGY_UPDATE_REPORT_ENABLE INSTANCE = new LIVE_STRATEGY_UPDATE_REPORT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_STRATEGY_UPDATE_REPORT_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_strategy_update_report_enable", "策略平台监听日志上报", bool, bool);
    }
}
