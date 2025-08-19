package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes45.dex */
public final class KTV_FAST_ENTER_ROOM_ENABLE extends SettingKey<Integer> {
    public static final KTV_FAST_ENTER_ROOM_ENABLE INSTANCE = new KTV_FAST_ENTER_ROOM_ENABLE();

    public KTV_FAST_ENTER_ROOM_ENABLE() {
        super("ktv_fast_enter_room_enable", "KTV快速进房开关", 1, 1);
    }
}
