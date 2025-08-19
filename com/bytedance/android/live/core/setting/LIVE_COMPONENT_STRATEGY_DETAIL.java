package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategyConfig;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes34.dex */
public final class LIVE_COMPONENT_STRATEGY_DETAIL extends SSettingKey<Map<String, ? extends LiveComponentStrategyConfig>> {
    public static final LIVE_COMPONENT_STRATEGY_DETAIL INSTANCE = new LIVE_COMPONENT_STRATEGY_DETAIL();

    public LIVE_COMPONENT_STRATEGY_DETAIL() {
        super("live_component_strategy_detail", new TypeToken<Map<String, ? extends LiveComponentStrategyConfig>>() { // from class: X.06q0
        }.getType(), (Object) null);
    }
}
