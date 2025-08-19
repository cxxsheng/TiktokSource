package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_VIDEO_SELF_PREVIEW_ENABLE extends SSettingKey<Boolean> {
    public static final LINK_VIDEO_SELF_PREVIEW_ENABLE INSTANCE = new LINK_VIDEO_SELF_PREVIEW_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_VIDEO_SELF_PREVIEW_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("live_video_room_self_guide_enable", "视频聊天室麦位自见开关", bool, bool);
    }
}
