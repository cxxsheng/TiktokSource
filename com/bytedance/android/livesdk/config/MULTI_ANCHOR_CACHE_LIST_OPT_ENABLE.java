package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_ANCHOR_CACHE_LIST_OPT_ENABLE extends SSettingKey<Boolean> {
    public static final MULTI_ANCHOR_CACHE_LIST_OPT_ENABLE INSTANCE = new MULTI_ANCHOR_CACHE_LIST_OPT_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_ANCHOR_CACHE_LIST_OPT_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("multi_anchor_cache_list_opt_enable", "PK&主播连线cacheList在leave消息时不清理", bool, bool);
    }
}
