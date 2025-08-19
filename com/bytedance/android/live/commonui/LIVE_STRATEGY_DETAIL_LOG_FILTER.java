package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_DETAIL_LOG_FILTER extends SettingKey<String[]> {
    public static final LIVE_STRATEGY_DETAIL_LOG_FILTER INSTANCE = new LIVE_STRATEGY_DETAIL_LOG_FILTER();

    public LIVE_STRATEGY_DETAIL_LOG_FILTER() {
        super("live_strategy_detail_log_filter", "策略ID列表过滤配置", new String[0], new String[0]);
    }
}
