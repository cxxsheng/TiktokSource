package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE extends SSettingKey<Integer> {
    public static final LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE INSTANCE = new LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE();

    public LIVE_PICKED_EMOJI_PHOTO_MAX_SIZE() {
        super("live_picked_emoji_photo_max_size", "订阅会员自定义表情选择用于裁剪的图片最大大小(KB)，超过则重新选择", 8192, 8192);
    }
}
