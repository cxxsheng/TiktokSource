package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdkapi.model.AdventureLynxPanelConfig;

/* loaded from: classes52.dex */
public final class LIVE_ADVENTURE_LYNX_PANEL extends SSettingKey<AdventureLynxPanelConfig> {
    public static final LIVE_ADVENTURE_LYNX_PANEL INSTANCE = new LIVE_ADVENTURE_LYNX_PANEL();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ADVENTURE_LYNX_PANEL() {
        AdventureLynxPanelConfig.Companion companion = AdventureLynxPanelConfig.Companion;
        super("live_adventure_lynx_setting", "奇遇连连玩法面板地址URL配置", companion.defaultConfig(), companion.defaultConfig());
    }
}
