package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT extends SSettingKey<Integer> {
    public static final LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT INSTANCE = new LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT();

    public LIVE_VIDEO_COMMENT_AWEME_LIST_PAGE_REQUEST_COUNT() {
        super("video_share_load_video_count", "短视频评论视频选择非首页请求个数", 12, 12);
    }
}
