package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class LIVE_INTERACT_FEED_VIEW_BLACK_LIST extends SSettingKey<List<? extends Integer>> {
    public static final LIVE_INTERACT_FEED_VIEW_BLACK_LIST INSTANCE = new LIVE_INTERACT_FEED_VIEW_BLACK_LIST();

    public LIVE_INTERACT_FEED_VIEW_BLACK_LIST() {
        super("live_interact_feed_view_black_list", "预览流兜底黑名单", new ArrayList(), new ArrayList());
    }
}
