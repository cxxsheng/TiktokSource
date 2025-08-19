package com.bytedance.android.livesdk.config;

/* loaded from: classes39.dex */
public final class LIVE_BYTE_SYNC_MESSAGE_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_BYTE_SYNC_MESSAGE_ENABLE INSTANCE = new LIVE_BYTE_SYNC_MESSAGE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_BYTE_SYNC_MESSAGE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_byte_sync_message_enable", "是否支持ByteSync消息", bool, bool);
    }
}
