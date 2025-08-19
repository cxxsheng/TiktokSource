package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_LYNX_GUEST_RANK_LIST_URL extends SSettingKey<String> {
    public static final LIVE_LYNX_GUEST_RANK_LIST_URL INSTANCE = new LIVE_LYNX_GUEST_RANK_LIST_URL();

    public LIVE_LYNX_GUEST_RANK_LIST_URL() {
        super("live_guest_contribute_list_url", "观众连线嘉宾贡献榜lynx url", (String) OtherwiseKt.otherwise(ThenKt.then(Boolean.valueOf(LiveFlavorUtils.isDouyin), "sslocal://webcast_lynxview?url=https%3A%2F%2Flf3-webcast.bytetos.com%2Fobj%2Fwebcast-new%2Fies%2Flive%2Fwebcast_native_lynx_douyin%2Fpages%2Flinkmic%2Fcontributionlist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_disable_show_avatar%253Alive_guest_battle_list_rule%253Alive_guest_send_gift_rule%2522%255D&gravity=bottom&type=popup&load_taro=0&rate_height=480"), OtherwiseKt.otherwise(ThenKt.then(Boolean.FALSE, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf3-webcast.bytetos.com%2Fobj%2Fwebcast-new%2Fies%2Flive%2Fwebcast_native_lynx_huoshan%2Fpages%2Flinkmic%2Fcontributionlist%2Ftemplate.js%3FinitialProps%3D%255B%2522current_room%2522%252C%2522current_user%2522%252C%2522linkmic%2522%252C%2522setting%253Alive_disable_show_avatar%253Alive_guest_battle_list_rule%253Alive_guest_send_gift_rule%2522%255D&gravity=bottom&type=popup&load_taro=0&rate_height=480"), "")), "", false);
    }
}
