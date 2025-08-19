package com.bytedance.android.live.openplatform.api;

import X.C0CHD;
import X.C1412410mkW;
import X.C1888507Lc;
import X.InterfaceC1470560oGJ;
import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformAudienceServiceDummy implements IOpenPlatformAudienceService {
    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void deleteMiniAppMountInfo() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public LayerDescriptor<? extends LayerContext> getAudienceMiniAppWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public Map<String, String> getCommonEventParams() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public Map<String, Object> getMiniAppCommonCardExtraParams(int i) {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public C0CHD getMiniAppLiveCastEntranceInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public InterfaceC1470560oGJ getOpenPlatformImageLoader() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public IBackendHandler getShelfInfoBackendHandler() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void hideMiniAppExplainCard() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void invokeLiveOpenApi(String appId, JSONObject params, LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public boolean isMiniAppExplainCardShowing() {
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSnowFlakeHide(boolean z) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSnowFlakeShow(C1888507Lc c1888507Lc) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void openMountedMiniApp(MountedMiniAppSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void openMountedMiniApp(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void openSnowFlake() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void preloadMiniAppContext(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void recordSnowFlakeShown() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void reportAudienceLiveProjectionWatch(boolean z) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void reportAudienceLiveProjectionWatchDuration(long j, boolean z) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportExplainCardShown(String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportMpLiveLinkClick() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportMpLiveLinkShow() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportSnowFlakeAnimShow() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void showMiniAppExplainCard() {
    }

    public OpenPlatformAudienceServiceDummy() {
        ServiceManager.registerService(IOpenPlatformAudienceService.class, this);
    }
}
