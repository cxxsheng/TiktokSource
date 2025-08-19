package com.bytedance.android.livesdk.config;

/* loaded from: classes52.dex */
public final class LIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT extends SSettingKey<Float> {
    public static final LIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT INSTANCE = new LIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_KTV_ROOM_AVATAR_PERFORMANCE_LIMIT() {
        Float fValueOf = Float.valueOf(7.58f);
        super("live_ktv_room_avatar_performance_limit", "KTV模式开启avatar演唱最低机型打分要求", fValueOf, fValueOf);
    }
}
