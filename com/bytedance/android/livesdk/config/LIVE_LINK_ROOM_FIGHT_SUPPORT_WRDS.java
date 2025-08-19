package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS extends SettingKey<Boolean> {
    public static final LIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS INSTANCE = new LIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_ROOM_FIGHT_SUPPORT_WRDS() {
        Boolean bool = Boolean.TRUE;
        super("live_link_room_fight_support_wrds", "跨房厅战是否支持WRDS", bool, bool);
    }
}
