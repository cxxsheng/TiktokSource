package com.bytedance.android.livesdk.config;

/* loaded from: classes16.dex */
public final class LIVE_ROOM_WEAK_NET_CONFIG extends SSettingKey<WeakNetRoomConfig> {
    public static final LIVE_ROOM_WEAK_NET_CONFIG INSTANCE = new LIVE_ROOM_WEAK_NET_CONFIG();

    public LIVE_ROOM_WEAK_NET_CONFIG() {
        super("live_room_weak_net_strategy_config", "弱网策略", new WeakNetRoomConfig(), new WeakNetRoomConfig());
    }
}
