package com.bytedance.android.livesdk.config;

/* loaded from: classes39.dex */
public final class LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE INSTANCE = new LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_MESSAGE_ZSTD_COMPRESS_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_message_zstd_compress_enable", "直播消息zstd压缩支持", bool, bool);
    }
}
