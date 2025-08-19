package com.bytedance.android.livesdk.chatroom.event;

/* loaded from: classes8.dex */
public class VideoTalkRoomEvent {
    public static final String BG_URL_DOUYIN = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_video_talk_all_bg.png";
    public static final String BG_URL_HOTSOON = "https://lf3-webcastcdn-tos.huoshanstatic.com/obj/live-android/ttlive_video_talk_all_hotsoon_bg.png";
    public int LIZ;
    public int bottomMargin;
    public int height;
    public int ktvBottomMargin;
    public int ktvExtMargin;
    public int ktvRightMargin;
    public int rightMargin;
    public int what;
    public int width;

    public VideoTalkRoomEvent(int i) {
        this.what = i;
    }
}
