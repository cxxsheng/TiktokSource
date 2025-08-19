package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_CHUNK_BACKEND_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_CHUNK_BACKEND_ENABLE INSTANCE = new LIVE_CHUNK_BACKEND_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CHUNK_BACKEND_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_backend_chunk_enable", "backend数据分段返回", bool, bool);
    }
}
