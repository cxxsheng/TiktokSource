package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX extends SettingKey<TeamFightLynxConfig> {
    public static final LIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX INSTANCE = new LIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX();

    public LIVE_TEAM_FIGHT_MANAGER_PANEL_LYNX() {
        super("live_team_fight_manager_panel_lynx", "团战灵活组队Lynx配置", new TeamFightLynxConfig(), new TeamFightLynxConfig());
    }
}
