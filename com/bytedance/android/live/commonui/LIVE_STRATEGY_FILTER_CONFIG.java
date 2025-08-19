package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_FILTER_CONFIG extends SettingKey<Map<String, ? extends Map<String, ? extends String>>> {
    public static final LIVE_STRATEGY_FILTER_CONFIG INSTANCE = new LIVE_STRATEGY_FILTER_CONFIG();

    public LIVE_STRATEGY_FILTER_CONFIG() {
        super("live_strategy_filter_config", "策略埋点过滤配置", new HashMap(), new HashMap());
    }
}
