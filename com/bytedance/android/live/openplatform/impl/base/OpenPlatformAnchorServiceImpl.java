package com.bytedance.android.live.openplatform.impl.base;

import X.C09T3;
import X.C0CHD;
import X.C1412410mkW;
import X.C1439540nSH;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1469440oEV;
import X.C1469600oEl;
import X.C1470070oFW;
import X.C1477390oRK;
import X.C1654106Sy;
import X.C1673506aA;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import X.InterfaceC1462230o2s;
import X.InterfaceC1468860oDZ;
import X.InterfaceC1469320oEJ;
import X.InterfaceC1469380oEP;
import X.InterfaceC1469430oEU;
import X.InterfaceC1474210oMC;
import X.InterfaceC314650CEy;
import android.content.Context;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.MemoryStatus;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class OpenPlatformAnchorServiceImpl implements IOpenPlatformAnchorService {
    public static final C1469440oEV Companion = new Object() { // from class: X.0oEV
    };
    public static final InterfaceC1469320oEJ diComponent;
    public InterfaceC1469380oEP miniAppAnchorService;
    public InterfaceC1469430oEU openApiService;

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        return this.miniAppAnchorService;
    }

    public final InterfaceC1469430oEU getOpenApiService() {
        return this.openApiService;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void clickAnchorToolbarMiniApp() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.clickAnchorToolbarMiniApp();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void closeShelfManagementPage() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.closeShelfManagementPage();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void openLiveCastingMiniApp() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openLiveCastingMiniApp();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openShelfManagementPage() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openShelfManagementPage();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportMpClick() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.reportMpClick();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportMpShow() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.reportMpShow();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void unmount() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.unmount();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public LayerDescriptor<? extends LayerContext> getAnchorMiniAppWidgetDescriptor() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getAnchorMiniAppWidgetDescriptor();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public int getCoexistComponent() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getCoexistComponent();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public Map<String, String> getCommonEventParams() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getCommonEventParams();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public MemoryStatus getMemoryStatus() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getMemoryStatus();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public C0CHD getMiniAppLiveCastEntranceInfo() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getMiniAppLiveCastEntranceInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public String getPreviewStarOrderId() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getPreviewStarOrderId();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public boolean isMiniAppMounted() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.LJ();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oEV] */
    static {
        C1469280oEF c1469280oEFLIZ = C1477390oRK.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1469280oEFLIZ, "create(...)");
        diComponent = c1469280oEFLIZ;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void recordMorePanelSnowFlakeShown() {
        boolean z;
        int i;
        OpenPlatformContext openPlatformContextLIZ;
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null && (openPlatformContextLIZ = interfaceC1469380oEP.LIZ()) != null && openPlatformContextLIZ.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        C1439540nSH.LIZJ(i, 2, 1);
    }

    public OpenPlatformAnchorServiceImpl() {
        C1469280oEF c1469280oEF = (C1469280oEF) diComponent;
        setMiniAppAnchorService(c1469280oEF.LIZIZ.get());
        setOpenApiService(c1469280oEF.LIZJ.get());
        ServiceManager.registerService(IOpenPlatformAnchorService.class, this);
        C09T3.LIZ();
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void clearLocalKVCache() {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MIGRATE_TIP_SHOW;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MORE_MINI_APP_DOT_SHOW_COUNT;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 0);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_COEXIST_GUIDE_SHOW;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool);
        PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_LIVE_DATA_BUBBLE;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, bool);
        PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_IMPORTANT_CARD_BUBBLE;
        pluginProperty5.getClass();
        C289910BHu.LJ(pluginProperty5, bool);
        PluginProperty<Boolean> pluginProperty6 = LivePluginProperties.LIVE_OPEN_PLATFORM_SHOW_SELLING_POINT_BUBBLE;
        pluginProperty6.getClass();
        C289910BHu.LJ(pluginProperty6, bool);
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void recordSnowFlakeShown() {
        int i;
        OpenPlatformContext openPlatformContextLIZ;
        OpenPlatformContext openPlatformContextLIZ2;
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null && (openPlatformContextLIZ2 = interfaceC1469380oEP.LIZ()) != null) {
            ((C1470070oFW) openPlatformContextLIZ2.LIZIZ(C1470070oFW.class)).LJIIJJI(true);
        }
        InterfaceC1469380oEP interfaceC1469380oEP2 = this.miniAppAnchorService;
        if (interfaceC1469380oEP2 != null && (openPlatformContextLIZ = interfaceC1469380oEP2.LIZ()) != null && openPlatformContextLIZ.LJ()) {
            i = 2;
        } else {
            i = 1;
        }
        C1439540nSH.LIZJ(i, 1, 1);
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public boolean isMorePanelMiniAppRedDotShowing() {
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        MiniAppEntrancePermissionResponse value;
        Integer numLIZ;
        if (!C1654106Sy.LIZ.getValue().booleanValue()) {
            return false;
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null || !value.permit || C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_APP) || (numLIZ = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_MORE_MINI_APP_DOT_SHOW_COUNT.LIZ()) == null || numLIZ.intValue() != 0) {
            return false;
        }
        return true;
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    public final void setOpenApiService(InterfaceC1469430oEU interfaceC1469430oEU) {
        this.openApiService = interfaceC1469430oEU;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void resumeLinkCastWhenSceneSwitched(InterfaceC1462230o2s interfaceC1462230o2s) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.resumeLinkCastWhenSceneSwitched(interfaceC1462230o2s);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public Map<String, Object> getMiniAppCommonCardExtraParams(int i) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.LIZJ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void mount(ShelfInfo shelfInfo) {
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.mount(shelfInfo);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openExplainCardSettingDialog(JSONObject mountData) {
        Intrinsics.checkNotNullParameter(mountData, "mountData");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openExplainCardSettingDialog(mountData);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void resumeLinkCastWhenSceneSwitched(InterfaceC314650CEy interfaceC314650CEy) {
        InterfaceC1469380oEP interfaceC1469380oEP;
        if ((interfaceC314650CEy instanceof InterfaceC1462230o2s) && (interfaceC1469380oEP = this.miniAppAnchorService) != null) {
            interfaceC1469380oEP.resumeLinkCastWhenSceneSwitched((InterfaceC1462230o2s) interfaceC314650CEy);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void pauseLinkCastWhenSceneSwitched(int i, InterfaceC1462230o2s interfaceC1462230o2s) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.pauseLinkCastWhenSceneSwitched(i, interfaceC1462230o2s);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void updateMemoryStatus(int i, boolean z) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.updateMemoryStatus(i, z);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openLiveMicroApp(schema, c1412410mkW);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void pauseLinkCastWhenSceneSwitched(int i, InterfaceC314650CEy interfaceC314650CEy) {
        InterfaceC1469380oEP interfaceC1469380oEP;
        if ((interfaceC314650CEy instanceof InterfaceC1462230o2s) && (interfaceC1469380oEP = this.miniAppAnchorService) != null) {
            interfaceC1469380oEP.pauseLinkCastWhenSceneSwitched(i, (InterfaceC1462230o2s) interfaceC314650CEy);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openMiniApp(String schema, C1469600oEl launchParams) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openMiniApp(schema, launchParams);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportBubbleShow(String mpId, String type) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.reportBubbleShow(mpId, type);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportDefaultOpenFirstExplainCardOn(String mpId, String source) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.reportDefaultOpenFirstExplainCardOn(mpId, source);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void notifyMiniAppStartLinkCastResult(boolean z, Surface surface, int i) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.notifyMiniAppStartLinkCastResult(z, surface, i);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAnchorService
    public void notifyMiniAppStopLinkCastResult(boolean z, JSONObject jSONObject, boolean z2) {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.LIZLLL(jSONObject, z, z2);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openCouponPage(Context context, int i, List<String> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openCouponPage(context, i, list);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void invokeLiveOpenApi(String appId, JSONObject params, final LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1469430oEU interfaceC1469430oEU = this.openApiService;
        if (interfaceC1469430oEU != null) {
            interfaceC1469430oEU.LIZLLL(appId, params, new InterfaceC1474210oMC() { // from class: X.0oER
                @Override // X.InterfaceC1474210oMC
                public final void LIZIZ(C1469420oET data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    callback.onSuccess(data.LIZ());
                }

                @Override // X.InterfaceC1474210oMC
                public final void LIZ(C1469420oET data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    callback.onError(data.LIZIZ, data.LIZ());
                }
            });
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void openChoosePage(String clickSource, String liveType, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.openChoosePage(clickSource, liveType, interfaceC1462190o2o);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public void reportExitMpBind(String mpId, String enterPosition, String exitSource) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.reportExitMpBind(mpId, enterPosition, exitSource);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService
    public LifecycleObserver getPreviewMiniAppWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam, String shootWay, InterfaceC1468860oDZ previewMiniAppWidget) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(previewMiniAppWidget, "previewMiniAppWidget");
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP.getPreviewMiniAppWidgetLifecycleObserver(context, viewGroup, previewSourceParam, shootWay, previewMiniAppWidget);
        }
        return null;
    }
}
