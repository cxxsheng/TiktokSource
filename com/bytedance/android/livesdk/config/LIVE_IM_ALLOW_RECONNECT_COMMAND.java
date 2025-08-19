package com.bytedance.android.livesdk.config;

/* loaded from: classes25.dex */
public final class LIVE_IM_ALLOW_RECONNECT_COMMAND extends SSettingKey<Boolean> {
    public static final LIVE_IM_ALLOW_RECONNECT_COMMAND INSTANCE = new LIVE_IM_ALLOW_RECONNECT_COMMAND();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_IM_ALLOW_RECONNECT_COMMAND() {
        Boolean bool = Boolean.FALSE;
        super("live_im_allow_reconnect_command", "直播消息支持reconnect命令", bool, bool);
    }
}
