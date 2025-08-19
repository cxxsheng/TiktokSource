package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class BYTE_SYNC_DEBUG_ENABLE extends SSettingKey<Boolean> {
    public static final BYTE_SYNC_DEBUG_ENABLE INSTANCE = new BYTE_SYNC_DEBUG_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public BYTE_SYNC_DEBUG_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("byte_sync_debug_enable", "ByteSync调试开关", bool, bool);
    }
}
