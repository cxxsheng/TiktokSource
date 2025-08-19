package com.bytedance.android.livesdk.config;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes8.dex */
public final class LIVE_ENTER_SPLIT_ENTRANCE extends SSettingKey<List<String>> {
    public static final LIVE_ENTER_SPLIT_ENTRANCE INSTANCE = new LIVE_ENTER_SPLIT_ENTRANCE();

    public LIVE_ENTER_SPLIT_ENTRANCE() {
        super("live_enter_split_entrance", "进房接口拆分的生效入口", CollectionsKt__CollectionsKt.mutableListOf("homepage_hot-live_cell", "homepage_hot-video_head", "recommend-video_head", "recommend-live_cell"), CollectionsKt__CollectionsKt.mutableListOf("homepage_hot-live_cell", "homepage_hot-video_head", "recommend-video_head", "recommend-live_cell"));
    }
}
