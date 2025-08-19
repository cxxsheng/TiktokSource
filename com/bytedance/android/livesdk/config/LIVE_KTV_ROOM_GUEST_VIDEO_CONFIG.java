package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes8.dex */
public final class LIVE_KTV_ROOM_GUEST_VIDEO_CONFIG extends SSettingKey<KtvRoomGuestVideoConfig> {
    public static final LIVE_KTV_ROOM_GUEST_VIDEO_CONFIG INSTANCE = new LIVE_KTV_ROOM_GUEST_VIDEO_CONFIG();

    public LIVE_KTV_ROOM_GUEST_VIDEO_CONFIG() {
        super("live_ktv_room_guest_video_config", "语音聊天室/KTV黑帧配置", new KtvRoomGuestVideoConfig(15, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, 540), new KtvRoomGuestVideoConfig(15, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, 540));
    }
}
