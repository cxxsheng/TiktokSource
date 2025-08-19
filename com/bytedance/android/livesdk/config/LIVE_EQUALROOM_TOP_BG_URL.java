package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_EQUALROOM_TOP_BG_URL extends SSettingKey<String> {
    public static final LIVE_EQUALROOM_TOP_BG_URL INSTANCE = new LIVE_EQUALROOM_TOP_BG_URL();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_EQUALROOM_TOP_BG_URL() {
        Object objThen = ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_equal_room_top_bg.png");
        Boolean bool = Boolean.FALSE;
        super("live_equalroom_top_bg_url", "平权九宫格观众端顶部背景图", (String) OtherwiseKt.otherwise(objThen, OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf3-webcastcdn-tos.huoshanstatic.com/obj/live-android/ttlive_equal_room_top_hotsoon_bg.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf3-webcastcdn-tos.bdxiguastatic.com/obj/live-android/ttlive_pk_top_bg.png"), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_pk_top_bg.png"))), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_equal_room_top_bg.png", false);
    }
}
