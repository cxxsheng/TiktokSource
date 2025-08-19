package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes45.dex */
public final class LIVE_STRATEGY_FILTER_CONFIG_V2 extends SettingKey<Map<String, ? extends Map<String, ? extends String>>> {
    public static final LIVE_STRATEGY_FILTER_CONFIG_V2 INSTANCE = new LIVE_STRATEGY_FILTER_CONFIG_V2();

    public LIVE_STRATEGY_FILTER_CONFIG_V2() {
        super("live_strategy_filter_config_v2", "策略埋点过滤配置V2", new HashMap(), new HashMap());
    }
}
