package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class LIVE_PAID_ROOM_CHANGE_TO_SCOPE extends SSettingKey<Boolean> {
    public static final LIVE_PAID_ROOM_CHANGE_TO_SCOPE INSTANCE = new LIVE_PAID_ROOM_CHANGE_TO_SCOPE();

    public LIVE_PAID_ROOM_CHANGE_TO_SCOPE() {
        super("live_paid_room_change_to_scope", "付费直播迁移至scope", Boolean.FALSE, Boolean.TRUE);
    }
}
