package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class MULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT extends SettingKey<Boolean> {
    public static final MULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT INSTANCE = new MULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_FEED_VIEW_PLAYER_FLUTTER_OPT() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_feed_view_player_flutter_opt", "多人场景预览流特定设备播放器抖动问题修复开关", bool, bool);
    }
}
