package com.bytedance.android.live.openplatform.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.room.api.IBackendHandler;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openplatform.api.OpenPlatformAudienceServiceDummy")
/* loaded from: classes52.dex */
public interface IMiddlewareOpenPlatformAudienceService extends IMiddlewareOpenPlatformService, IService {
    IBackendHandler getShelfInfoBackendHandler();

    void hideMiniAppExplainCard();

    void openMountedMiniApp(MountedMiniAppSource mountedMiniAppSource);

    void reportAudienceLiveProjectionWatch(boolean z);

    void reportAudienceLiveProjectionWatchDuration(long j, boolean z);

    void showMiniAppExplainCard();
}
