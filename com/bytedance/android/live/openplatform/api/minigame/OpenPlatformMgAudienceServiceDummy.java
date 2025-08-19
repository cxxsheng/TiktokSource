package com.bytedance.android.live.openplatform.api.minigame;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OpenPlatformMgAudienceServiceDummy implements IOpenPlatformMgAudienceService {
    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public LayerDescriptor<? extends LayerContext> getAudienceMiniGameWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public String getMicroGameInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void notifyRoomOnBackground(boolean z) {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void openMountedMiniGame(MountedMiniGameSource source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void reportMpClick(MountedMiniGameSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void reportMpShow() {
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void setMountStatus(boolean z) {
    }

    public OpenPlatformMgAudienceServiceDummy() {
        ServiceManager.registerService(IOpenPlatformMgAudienceService.class, this);
    }
}
