package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;

/* loaded from: classes52.dex */
public final class FASTMATCH_OPTIMIZE_V2_ENABLE extends SSettingKey<LiveFastMatchOptV2Config> {
    public static final FASTMATCH_OPTIMIZE_V2_ENABLE INSTANCE;

    static {
        FASTMATCH_OPTIMIZE_V2_ENABLE fastmatch_optimize_v2_enable = new FASTMATCH_OPTIMIZE_V2_ENABLE();
        INSTANCE = fastmatch_optimize_v2_enable;
        fastmatch_optimize_v2_enable.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public FASTMATCH_OPTIMIZE_V2_ENABLE() {
        super("fast_match_optimize_v2_enable", "快速匹配优化二期是否开启", new LiveFastMatchOptV2Config(), new LiveFastMatchOptV2Config());
    }
}
