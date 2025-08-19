package com.bytedance.android.live.openplatform.api;

import X.C1888507Lc;
import X.InterfaceC1470560oGJ;
import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.live.openplatform.impl.base.OpenPlatformAudienceServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.openplatform.api.OpenPlatformAudienceServiceDummy")
/* loaded from: classes25.dex */
public interface IOpenPlatformAudienceService extends IOpenPlatformService, IMiddlewareOpenPlatformAudienceService {
    void deleteMiniAppMountInfo();

    LayerDescriptor<? extends LayerContext> getAudienceMiniAppWidgetDescriptor();

    InterfaceC1470560oGJ getOpenPlatformImageLoader();

    boolean isMiniAppExplainCardShowing();

    void onSei(String str);

    void onSnowFlakeHide(boolean z);

    void onSnowFlakeShow(C1888507Lc c1888507Lc);

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    void openMountedMiniApp(MountedMiniAppSource mountedMiniAppSource);

    void openMountedMiniApp(String str);

    void openSnowFlake();

    void preloadMiniAppContext(Context context, DataCenter dataCenter);

    void recordSnowFlakeShown();

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    void reportAudienceLiveProjectionWatch(boolean z);

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    void reportAudienceLiveProjectionWatchDuration(long j, boolean z);

    void reportExplainCardShown(String str);

    void reportMpLiveLinkClick();

    void reportMpLiveLinkShow();

    void reportSnowFlakeAnimShow();
}
