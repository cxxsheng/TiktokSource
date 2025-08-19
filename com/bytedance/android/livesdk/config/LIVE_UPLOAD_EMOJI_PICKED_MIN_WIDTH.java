package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes23.dex */
public final class LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH extends SSettingKey<Integer> {
    public static final LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH INSTANCE = new LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH() {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        super("live_upload_emoji_picked_min_width", "订阅会员自定义表情裁剪选择图片最小宽度px", numValueOf, numValueOf);
    }
}
