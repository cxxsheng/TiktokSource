package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_PK_GUEST_MESSAGE_LATE_FIX extends SSettingKey<Boolean> {
    public static final LIVE_PK_GUEST_MESSAGE_LATE_FIX INSTANCE = new LIVE_PK_GUEST_MESSAGE_LATE_FIX();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PK_GUEST_MESSAGE_LATE_FIX() {
        Boolean bool = Boolean.TRUE;
        super("live_pk_guest_message_late_fix", "fix:pk中嘉宾上麦消息晚于首帧到达，导致主播侧看不到嘉宾", bool, bool);
    }
}
