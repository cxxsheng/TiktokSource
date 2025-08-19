package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM extends SSettingKey<Boolean> {
    public static final LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM INSTANCE = new LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ROOM_ENABLE_INTERCEPT_CLOSE_ROOM() {
        Boolean bool = Boolean.TRUE;
        super("live_room_enable_intercept_close_room", "是否允许拦截退房按钮点击", bool, bool);
    }
}
