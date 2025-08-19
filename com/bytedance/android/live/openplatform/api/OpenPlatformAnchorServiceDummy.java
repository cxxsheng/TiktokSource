package com.bytedance.android.live.openplatform.api;

import X.C0CHD;
import X.C1412410mkW;
import X.C1469600oEl;
import X.InterfaceC1462190o2o;
import X.InterfaceC1462230o2s;
import X.InterfaceC1468860oDZ;
import X.InterfaceC314650CEy;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class OpenPlatformAnchorServiceDummy implements IOpenPlatformAnchorService {
    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void clearLocalKVCache() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void clickAnchorToolbarMiniApp() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void closeShelfManagementPage() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public LayerDescriptor<? extends LayerContext> getAnchorMiniAppWidgetDescriptor() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public int getCoexistComponent() {
        return 0;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public Map<String, String> getCommonEventParams() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public MemoryStatus getMemoryStatus() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public C0CHD getMiniAppLiveCastEntranceInfo() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public LifecycleObserver getPreviewMiniAppWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String shootWay, InterfaceC1468860oDZ previewMiniAppWidget) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(previewMiniAppWidget, "previewMiniAppWidget");
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public String getPreviewStarOrderId() {
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void invokeLiveOpenApi(String appId, JSONObject params, LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public boolean isMiniAppMounted() {
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public boolean isMorePanelMiniAppRedDotShowing() {
        return false;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void mount(ShelfInfo shelfInfo) {
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void notifyMiniAppStopLinkCastResult(boolean z, JSONObject jSONObject, boolean z2) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openChoosePage(String clickSource, String liveType, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openCouponPage(Context context, int i, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openExplainCardSettingDialog(JSONObject mountData) {
        Intrinsics.checkNotNullParameter(mountData, "mountData");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void openLiveCastingMiniApp() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openMiniApp(String schema, C1469600oEl launchParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openShelfManagementPage() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void pauseLinkCastWhenSceneSwitched(int i, InterfaceC314650CEy interfaceC314650CEy) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void pauseLinkCastWhenSceneSwitched(int i, InterfaceC1462230o2s interfaceC1462230o2s) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void recordMorePanelSnowFlakeShown() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void recordSnowFlakeShown() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportBubbleShow(String mpId, String type) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportDefaultOpenFirstExplainCardOn(String mpId, String source) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportExitMpBind(String mpId, String enterPosition, String exitSource) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportMpClick() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportMpShow() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void resumeLinkCastWhenSceneSwitched(InterfaceC314650CEy interfaceC314650CEy) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void resumeLinkCastWhenSceneSwitched(InterfaceC1462230o2s interfaceC1462230o2s) {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void unmount() {
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void updateMemoryStatus(int i, boolean z) {
    }

    public OpenPlatformAnchorServiceDummy() {
        ServiceManager.registerService(IOpenPlatformAnchorService.class, this);
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public Map<String, Object> getMiniAppCommonCardExtraParams(int i) {
        return MapsKt__MapsKt.emptyMap();
    }
}
