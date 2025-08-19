package com.bytedance.android.livesdk.config;

import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes52.dex */
public final class LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2 extends SSettingKey<GameLiveEnterOptimizeConfig> {
    public static final LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2 INSTANCE = new LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2();

    public LIVE_GAME_ENTER_ROOM_OPTIMIZE_V2() {
        super("live_game_enter_room_optimize_v2", "游戏直播间进房优化二期", new GameLiveEnterOptimizeConfig(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), new GameLiveEnterOptimizeConfig(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()));
    }
}
