package com.bytedance.android.livesdk.config;

/* loaded from: classes.dex */
public final class LIVE_SCHEMA_HANDLE_SWITCH extends SSettingKey<Boolean> {
    public static final LIVE_SCHEMA_HANDLE_SWITCH INSTANCE = new LIVE_SCHEMA_HANDLE_SWITCH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_SCHEMA_HANDLE_SWITCH() {
        Boolean bool = Boolean.TRUE;
        super("live_schema_handle_switch", "点歌台schema处理开关", bool, bool);
    }
}
