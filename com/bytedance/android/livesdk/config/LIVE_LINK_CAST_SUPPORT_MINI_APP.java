package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_CAST_SUPPORT_MINI_APP extends SSettingKey<Boolean> {
    public static final LIVE_LINK_CAST_SUPPORT_MINI_APP INSTANCE = new LIVE_LINK_CAST_SUPPORT_MINI_APP();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_CAST_SUPPORT_MINI_APP() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_video_chat_room_cast_native_app", "聊天室场景是否支持小程序投屏", bool, bool);
    }
}
