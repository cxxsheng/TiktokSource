package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_ROOM_CALL_LINK_GUIDE_URL extends SSettingKey<String> {
    public static final LIVE_ROOM_CALL_LINK_GUIDE_URL INSTANCE = new LIVE_ROOM_CALL_LINK_GUIDE_URL();

    public LIVE_ROOM_CALL_LINK_GUIDE_URL() {
        super("live_room_call_link_guide_url", "召集连线的动画", (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/icon_call_link_douyin_v3.webp"), OtherwiseKt.otherwise(ThenKt.then(Boolean.FALSE, "https://lf3-webcastcdn-tos.huoshanstatic.com/obj/live-android/icon_call_link_hs_v3.webp"), "")), "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/icon_call_link_douyin_v3.webp", false);
    }
}
