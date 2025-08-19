package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_MIX_INVALID_SEI_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_VIDEO_MIX_INVALID_SEI_ENABLE INSTANCE = new LIVE_VIDEO_MIX_INVALID_SEI_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_MIX_INVALID_SEI_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("live_video_mix_invalid_sei_enable", "是否允许RTC客户端合流时候刷新sei配置", bool, bool);
    }
}
