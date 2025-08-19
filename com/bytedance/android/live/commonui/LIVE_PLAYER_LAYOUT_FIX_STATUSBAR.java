package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_PLAYER_LAYOUT_FIX_STATUSBAR extends SettingKey<Boolean> {
    public static final LIVE_PLAYER_LAYOUT_FIX_STATUSBAR INSTANCE = new LIVE_PLAYER_LAYOUT_FIX_STATUSBAR();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PLAYER_LAYOUT_FIX_STATUSBAR() {
        Boolean bool = Boolean.FALSE;
        super("live_player_layout_fix_statusbar", "播放器布局修复statusbar的高度问题", bool, bool);
    }
}
