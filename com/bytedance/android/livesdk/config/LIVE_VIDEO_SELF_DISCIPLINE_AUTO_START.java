package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_SELF_DISCIPLINE_AUTO_START extends SSettingKey<Boolean> {
    public static final LIVE_VIDEO_SELF_DISCIPLINE_AUTO_START INSTANCE = new LIVE_VIDEO_SELF_DISCIPLINE_AUTO_START();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_VIDEO_SELF_DISCIPLINE_AUTO_START() {
        Boolean bool = Boolean.TRUE;
        super("live_video_self_discipline_auto_start", "自律模式是否支持自动开启", bool, bool);
    }
}
