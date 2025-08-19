package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_COMMENT_INTERACT_APPLY extends SSettingKey<Boolean> {
    public static final LIVE_COMMENT_INTERACT_APPLY INSTANCE = new LIVE_COMMENT_INTERACT_APPLY();

    public LIVE_COMMENT_INTERACT_APPLY() {
        super("live_comment_interact_apply", Boolean.TRUE, "公屏区评论连线能力实验", "false:不展示", "true:展示");
    }
}
