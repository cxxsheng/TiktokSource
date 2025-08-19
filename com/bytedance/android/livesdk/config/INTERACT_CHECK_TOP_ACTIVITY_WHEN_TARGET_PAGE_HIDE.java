package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE extends SSettingKey<Boolean> {
    public static final INTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE INSTANCE = new INTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERACT_CHECK_TOP_ACTIVITY_WHEN_TARGET_PAGE_HIDE() {
        Boolean bool = Boolean.TRUE;
        super("interact_check_top_activity_when_target_page_hide", "fragment detatch的时候检查top activity", bool, bool);
    }
}
