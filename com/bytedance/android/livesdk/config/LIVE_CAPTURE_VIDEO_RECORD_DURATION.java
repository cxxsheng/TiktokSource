package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CAPTURE_VIDEO_RECORD_DURATION extends SSettingKey<Float> {
    public static final LIVE_CAPTURE_VIDEO_RECORD_DURATION INSTANCE = new LIVE_CAPTURE_VIDEO_RECORD_DURATION();

    public LIVE_CAPTURE_VIDEO_RECORD_DURATION() {
        super("live_capture_video_record_duration", Float.valueOf(0.0f), "全链路视频采集时长，单位秒");
    }
}
