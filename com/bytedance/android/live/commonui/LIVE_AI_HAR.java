package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.ai.LiveHARConfig;

/* loaded from: classes16.dex */
public final class LIVE_AI_HAR extends SettingKey<LiveHARConfig> {
    public static final LIVE_AI_HAR INSTANCE = new LIVE_AI_HAR();

    public LIVE_AI_HAR() {
        super("live_ai_har", (Class<LiveHARConfig>) LiveHARConfig.class, "直播HAR配置", new LiveHARConfig(), new LiveHARConfig());
    }
}
