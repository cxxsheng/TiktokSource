package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.message.LiveImMessageStrategyWsFirstConfig;

/* loaded from: classes27.dex */
public final class LIVE_IM_STRATEGY_WS_FIRST extends SSettingKey<LiveImMessageStrategyWsFirstConfig> {
    public static final LIVE_IM_STRATEGY_WS_FIRST INSTANCE = new LIVE_IM_STRATEGY_WS_FIRST();

    public LIVE_IM_STRATEGY_WS_FIRST() {
        super("live_im_strategy_ws_first", "房间消息是否直接建立长连", new LiveImMessageStrategyWsFirstConfig(), new LiveImMessageStrategyWsFirstConfig());
    }
}
