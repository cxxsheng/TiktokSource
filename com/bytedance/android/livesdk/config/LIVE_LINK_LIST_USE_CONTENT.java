package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_LIST_USE_CONTENT extends SSettingKey<Boolean> {
    public static final LIVE_LINK_LIST_USE_CONTENT INSTANCE = new LIVE_LINK_LIST_USE_CONTENT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_LIST_USE_CONTENT() {
        Boolean bool = Boolean.TRUE;
        super("live_link_list_use_content", "连麦列表是否用content，废弃extra", bool, bool);
    }
}
