package com.bytedance.android.live.openplatform.api.minigame;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformMgAudienceServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openplatform.api.minigame.OpenPlatformMgAudienceServiceDummy")
/* loaded from: classes34.dex */
public interface IOpenPlatformMgAudienceService extends IOpenPlatformMgService {
    LayerDescriptor<? extends LayerContext> getAudienceMiniGameWidgetDescriptor();

    String getMicroGameInfo();

    void notifyRoomOnBackground(boolean z);

    void openMountedMiniGame(MountedMiniGameSource mountedMiniGameSource, String str);

    void reportMpClick(MountedMiniGameSource mountedMiniGameSource);

    void reportMpShow();

    void setMountStatus(boolean z);
}
