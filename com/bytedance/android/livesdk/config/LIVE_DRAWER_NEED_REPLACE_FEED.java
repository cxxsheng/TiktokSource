package com.bytedance.android.livesdk.config;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public final class LIVE_DRAWER_NEED_REPLACE_FEED extends SSettingKey<List<? extends String>> {
    public static final LIVE_DRAWER_NEED_REPLACE_FEED INSTANCE = new LIVE_DRAWER_NEED_REPLACE_FEED();

    public LIVE_DRAWER_NEED_REPLACE_FEED() {
        super("live_drawer_need_replace_feed", "是否用外部接口替换推荐", new ArrayList(), CollectionsKt__CollectionsKt.mutableListOf("homepage_fresh*", "homepage_hot_video_head", "homepage_hot_live_cell"));
    }
}
