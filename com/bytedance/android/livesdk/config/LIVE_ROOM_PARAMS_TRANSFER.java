package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_ROOM_PARAMS_TRANSFER extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_PARAMS_TRANSFER INSTANCE = new LIVE_ROOM_PARAMS_TRANSFER();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_PARAMS_TRANSFER() {
        Boolean bool = Boolean.TRUE;
        super("live_room_params_transfer", "进房参数传递通用方案", bool, bool);
    }
}
