package com.bytedance.android.livesdk.config;

/* loaded from: classes23.dex */
public final class MULTIPLE_ROOM_INFO_API_SIZE_LIMIT extends SSettingKey<Integer> {
    public static final MULTIPLE_ROOM_INFO_API_SIZE_LIMIT INSTANCE = new MULTIPLE_ROOM_INFO_API_SIZE_LIMIT();

    public MULTIPLE_ROOM_INFO_API_SIZE_LIMIT() {
        super("multiple_room_info_api_size_limit", "房间信息接口单次请求的个数", 25, 25);
    }
}
