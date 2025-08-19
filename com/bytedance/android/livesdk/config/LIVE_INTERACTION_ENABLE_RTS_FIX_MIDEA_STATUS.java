package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS extends SSettingKey<Boolean> {
    public static final LIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS INSTANCE = new LIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_INTERACTION_ENABLE_RTS_FIX_MIDEA_STATUS() {
        Boolean bool = Boolean.TRUE;
        super("live_interaction_enable_rts_fix_media_status", "是否允许rts校准音视频状态", bool, bool);
    }
}
