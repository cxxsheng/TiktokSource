package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_ANCHOR_BACKUP_STREAM_DISABLE extends SSettingKey<Boolean> {
    public static final MULTI_ANCHOR_BACKUP_STREAM_DISABLE INSTANCE = new MULTI_ANCHOR_BACKUP_STREAM_DISABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_ANCHOR_BACKUP_STREAM_DISABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_multi_linker_backup_stream_disable", "多人主播连线主备流开关", bool, bool);
    }
}
