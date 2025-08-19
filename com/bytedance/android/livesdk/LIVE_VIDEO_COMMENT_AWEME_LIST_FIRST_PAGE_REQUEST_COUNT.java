package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT extends SSettingKey<Integer> {
    public static final LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT INSTANCE = new LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT();

    public LIVE_VIDEO_COMMENT_AWEME_LIST_FIRST_PAGE_REQUEST_COUNT() {
        super("video_share_load_video_count_first", "短视频评论视频选择首页请求个数", 20, 20);
    }
}
