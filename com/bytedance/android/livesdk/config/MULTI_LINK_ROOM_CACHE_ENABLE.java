package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_LINK_ROOM_CACHE_ENABLE extends SSettingKey<Boolean> {
    public static final MULTI_LINK_ROOM_CACHE_ENABLE INSTANCE = new MULTI_LINK_ROOM_CACHE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_ROOM_CACHE_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("multi_link_room_cache_enable", "多人场景是否启用roomCache机制", bool, bool);
    }
}
