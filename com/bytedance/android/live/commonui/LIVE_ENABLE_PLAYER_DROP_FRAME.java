package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes16.dex */
public final class LIVE_ENABLE_PLAYER_DROP_FRAME extends SettingKey<Integer> {
    public static final LIVE_ENABLE_PLAYER_DROP_FRAME INSTANCE = new LIVE_ENABLE_PLAYER_DROP_FRAME();

    public LIVE_ENABLE_PLAYER_DROP_FRAME() {
        super("live_sdk_enable_player_drop_frame", "是否开启播放器丢帧", 0, 0);
    }
}
