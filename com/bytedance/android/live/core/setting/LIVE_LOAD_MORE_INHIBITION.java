package com.bytedance.android.live.core.setting;

import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes52.dex */
public final class LIVE_LOAD_MORE_INHIBITION extends SSettingKey<Integer> {
    public static final LIVE_LOAD_MORE_INHIBITION INSTANCE = new LIVE_LOAD_MORE_INHIBITION();

    public LIVE_LOAD_MORE_INHIBITION() {
        super("live_load_more_inhibition", "首个直播间loadMore回调抑制", 0, 0, "0:对照组", "1:延迟到P1交互层加载完成", "2:延迟到P2交互层加载完成", "3:延迟到交互层加载完成", "4:延迟到滑动操作时或不执行");
    }
}
