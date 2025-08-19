package com.bytedance.android.livesdk;

import X.C670260QAr;
import com.bytedance.android.livesdk.config.InteractPlayViewConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.google.gson.reflect.TypeToken;
import java.util.Map;

/* loaded from: classes2.dex */
public final class LIVE_PLAYER_VIEW_LAYOUT_CONFIG extends SSettingKey<Map<Integer, ? extends InteractPlayViewConfig>> {
    public static final LIVE_PLAYER_VIEW_LAYOUT_CONFIG INSTANCE;

    static {
        LIVE_PLAYER_VIEW_LAYOUT_CONFIG live_player_view_layout_config = new LIVE_PLAYER_VIEW_LAYOUT_CONFIG();
        INSTANCE = live_player_view_layout_config;
        live_player_view_layout_config.setPreloadCache(SlowFuncOpt.isEnableSettingPreload());
    }

    public LIVE_PLAYER_VIEW_LAYOUT_CONFIG() {
        super("live_player_view_layout_config", new TypeToken<Map<Integer, ? extends InteractPlayViewConfig>>() { // from class: X.0Fla
        }.getType(), C670260QAr.LIZ());
    }
}
