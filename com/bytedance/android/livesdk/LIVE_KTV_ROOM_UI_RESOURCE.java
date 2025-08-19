package com.bytedance.android.livesdk;

import com.bytedance.android.livesdk.config.KtvRoomUIResource;
import com.bytedance.android.livesdk.config.SSettingKey;

/* loaded from: classes8.dex */
public final class LIVE_KTV_ROOM_UI_RESOURCE extends SSettingKey<KtvRoomUIResource> {
    public static final LIVE_KTV_ROOM_UI_RESOURCE INSTANCE = new LIVE_KTV_ROOM_UI_RESOURCE();

    public LIVE_KTV_ROOM_UI_RESOURCE() {
        super("live_ktv_ui_resource_config", "KTV房间UI资源", KtvRoomUIResource.LIZ(), KtvRoomUIResource.LIZ());
    }
}
