package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW extends SSettingKey<Boolean> {
    public static final LIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW INSTANCE = new LIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW();

    public LIVE_ANCHOR_ONLY_JOIN_THROUGH_INVITE_SHOW() {
        super("live_anchor_only_join_through_invite_show", "主播连线申请显示“仅允许通过邀请连线”入口", Boolean.TRUE, Boolean.FALSE);
    }
}
