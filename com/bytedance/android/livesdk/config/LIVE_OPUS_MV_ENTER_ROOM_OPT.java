package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class LIVE_OPUS_MV_ENTER_ROOM_OPT extends SettingKey<Boolean> {
    public static final LIVE_OPUS_MV_ENTER_ROOM_OPT INSTANCE = new LIVE_OPUS_MV_ENTER_ROOM_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_OPUS_MV_ENTER_ROOM_OPT() {
        Boolean bool = Boolean.TRUE;
        super("live_opus_mv_enter_room_opt", "新mv进房跳变优化", bool, bool);
    }
}
