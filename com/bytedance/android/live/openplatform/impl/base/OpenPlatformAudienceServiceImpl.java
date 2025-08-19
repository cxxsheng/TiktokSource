package com.bytedance.android.live.openplatform.impl.base;

import X.AbstractC1461890o2K;
import X.AbstractC1465370o7w;
import X.C09T3;
import X.C0CHD;
import X.C1412410mkW;
import X.C1439540nSH;
import X.C1461940o2P;
import X.C1469280oEF;
import X.C1469820oF7;
import X.C1470070oFW;
import X.C1473370oKq;
import X.C1477390oRK;
import X.C1888507Lc;
import X.C2359291HGy;
import X.InterfaceC1469320oEJ;
import X.InterfaceC1469430oEU;
import X.InterfaceC1470050oFU;
import X.InterfaceC1470560oGJ;
import X.InterfaceC1474210oMC;
import android.content.Context;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.livesdkapi.openplatform.LiveOpenApiCallback;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class OpenPlatformAudienceServiceImpl implements IOpenPlatformAudienceService {
    public static final C1469820oF7 Companion = new Object() { // from class: X.0oF7
    };
    public static final InterfaceC1469320oEJ diComponent;
    public InterfaceC1470050oFU miniAppAudienceService;
    public InterfaceC1469430oEU openApiService;

    public final InterfaceC1470050oFU getMiniAppAudienceService() {
        return this.miniAppAudienceService;
    }

    public final InterfaceC1469430oEU getOpenApiService() {
        return this.openApiService;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public InterfaceC1470560oGJ getOpenPlatformImageLoader() {
        return ImageLoader.LIZ;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void hideMiniAppExplainCard() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.hideMiniAppExplainCard();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void openSnowFlake() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.openSnowFlake();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportMpLiveLinkClick() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.reportMpLiveLinkClick();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportMpLiveLinkShow() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.reportMpLiveLinkShow();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportSnowFlakeAnimShow() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.reportSnowFlakeAnimShow();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void showMiniAppExplainCard() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.showMiniAppExplainCard();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public LayerDescriptor<? extends LayerContext> getAudienceMiniAppWidgetDescriptor() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.getAudienceMiniAppWidgetDescriptor();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public Map<String, String> getCommonEventParams() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.getCommonEventParams();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public C0CHD getMiniAppLiveCastEntranceInfo() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.getMiniAppLiveCastEntranceInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public IBackendHandler getShelfInfoBackendHandler() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.getShelfInfoBackendHandler();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public boolean isMiniAppExplainCardShowing() {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.isMiniAppExplainCardShowing();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oF7] */
    static {
        C1469280oEF c1469280oEFLIZ = C1477390oRK.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1469280oEFLIZ, "create(...)");
        diComponent = c1469280oEFLIZ;
    }

    public OpenPlatformAudienceServiceImpl() {
        C1469280oEF c1469280oEF = (C1469280oEF) diComponent;
        setMiniAppAudienceService(c1469280oEF.LIZLLL.get());
        setOpenApiService(c1469280oEF.LIZJ.get());
        ServiceManager.registerService(IOpenPlatformAudienceService.class, this);
        C09T3.LIZ();
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void deleteMiniAppMountInfo() {
        InterfaceC1470050oFU interfaceC1470050oFU;
        OpenPlatformContext openPlatformContextLIZ;
        AbstractC1461890o2K.d.getClass();
        if (C1461940o2P.LIZIZ() != null && (interfaceC1470050oFU = this.miniAppAudienceService) != null && (openPlatformContextLIZ = interfaceC1470050oFU.LIZ()) != null) {
            ((AudienceShelfInfoService) openPlatformContextLIZ.LIZIZ(AudienceShelfInfoService.class)).LJI();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void recordSnowFlakeShown() {
        int i;
        OpenPlatformContext openPlatformContextLIZ;
        OpenPlatformContext openPlatformContextLIZ2;
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null && (openPlatformContextLIZ2 = interfaceC1470050oFU.LIZ()) != null) {
            ((C1470070oFW) openPlatformContextLIZ2.LIZIZ(C1470070oFW.class)).LJIIJJI(false);
        }
        InterfaceC1470050oFU interfaceC1470050oFU2 = this.miniAppAudienceService;
        if (interfaceC1470050oFU2 != null && (openPlatformContextLIZ = interfaceC1470050oFU2.LIZ()) != null && openPlatformContextLIZ.LJ()) {
            i = 4;
        } else {
            i = 3;
        }
        C1439540nSH.LIZJ(i, 1, 2);
    }

    public final void setMiniAppAudienceService(InterfaceC1470050oFU interfaceC1470050oFU) {
        this.miniAppAudienceService = interfaceC1470050oFU;
    }

    public final void setOpenApiService(InterfaceC1469430oEU interfaceC1469430oEU) {
        this.openApiService = interfaceC1469430oEU;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSnowFlakeHide(boolean z) {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.LJII();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSnowFlakeShow(C1888507Lc c1888507Lc) {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.onSnowFlakeShow(c1888507Lc);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void reportAudienceLiveProjectionWatch(boolean z) {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.reportAudienceLiveProjectionWatch(z);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformService
    public Map<String, Object> getMiniAppCommonCardExtraParams(int i) {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            return interfaceC1470050oFU.LIZJ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void onSei(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.onSei(sei);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void openMountedMiniApp(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.openMountedMiniApp(location);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void openMountedMiniApp(MountedMiniAppSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.openMountedMiniApp(source);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void reportExplainCardShown(String showType) {
        OpenPlatformContext openPlatformContextLIZ;
        long jLJFF;
        long jLJII;
        long j;
        String str;
        String strValueOf;
        Intrinsics.checkNotNullParameter(showType, "showType");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null && (openPlatformContextLIZ = interfaceC1470050oFU.LIZ()) != null) {
            AbstractC1465370o7w abstractC1465370o7wLIZIZ = openPlatformContextLIZ.LIZIZ(C1470070oFW.class);
            PerformanceScene performanceScene = PerformanceScene.EXPLAIN_CARD;
            C1473370oKq.LIZIZ(performanceScene).LIZIZ();
            boolean zLIZJ = C1473370oKq.LIZIZ(performanceScene).LIZJ("is_from_enter");
            PerformanceScene performanceScene2 = PerformanceScene.MINI_APP_CONTEXT;
            long jLJI = C1473370oKq.LIZIZ(performanceScene2).LJI("audience_enter_room_duration");
            if (zLIZJ) {
                jLJFF = C1473370oKq.LIZIZ(performanceScene).LJFF();
                jLJII = C1473370oKq.LIZIZ(performanceScene2).LJII();
            } else {
                jLJFF = C1473370oKq.LIZIZ(performanceScene).LJFF();
                jLJII = C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJII();
            }
            long j2 = jLJFF - jLJII;
            if (zLIZJ) {
                j = jLJI + j2;
            } else {
                j = j2;
            }
            long jLIZLLL = C1473370oKq.LIZIZ(performanceScene2).LIZLLL("context_initialized", "start");
            long jLIZLLL2 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("audience_widget_loaded", "start");
            long jLIZLLL3 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("card_show_finish", "card_show_start");
            long jLIZLLL4 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("toolbar_anim_finish", "toolbar_anim_start");
            long jLIZLLL5 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("finish", "card_anim_start");
            Pair[] pairArr = new Pair[9];
            if (zLIZJ) {
                str = "enter";
            } else {
                str = "msg";
            }
            pairArr[0] = TuplesKt.to("toolbar_im_source", str);
            if (zLIZJ) {
                strValueOf = String.valueOf(jLJI);
            } else {
                strValueOf = "0";
            }
            pairArr[1] = TuplesKt.to("enter_room_duration", strValueOf);
            pairArr[2] = TuplesKt.to("duration", String.valueOf(j2));
            pairArr[3] = TuplesKt.to("total_duration", String.valueOf(j));
            pairArr[4] = TuplesKt.to("context_init_duration", String.valueOf(jLIZLLL));
            pairArr[5] = TuplesKt.to("ui_init_duration", String.valueOf(jLIZLLL2));
            pairArr[6] = TuplesKt.to("draw_duration", String.valueOf(jLIZLLL3));
            pairArr[7] = TuplesKt.to("toolbar_anim_duration", String.valueOf(jLIZLLL4));
            pairArr[8] = TuplesKt.to("card_anim_duration", String.valueOf(jLIZLLL5));
            Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            mapMutableMapOf.putAll(C1470070oFW.LJII(zLIZJ));
            MapsKt__MapsKt.emptyMap();
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("room_id", String.valueOf(abstractC1465370o7wLIZIZ.getOpenPlatformContext().f)), TuplesKt.to("show_type", showType));
            mapMutableMapOf2.putAll(mapMutableMapOf);
            iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_entrance_explain_card_fp_cost", false, mapMutableMapOf2, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService, com.bytedance.android.live.openplatform.api.IMiddlewareOpenPlatformAudienceService
    public void reportAudienceLiveProjectionWatchDuration(long j, boolean z) {
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.reportAudienceLiveProjectionWatchDuration(j, z);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void openLiveMicroApp(String schema, C1412410mkW c1412410mkW) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.openLiveMicroApp(schema, c1412410mkW);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService
    public void preloadMiniAppContext(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1470050oFU interfaceC1470050oFU = this.miniAppAudienceService;
        if (interfaceC1470050oFU != null) {
            interfaceC1470050oFU.LJFF(context, dataCenter);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.IOpenPlatformService
    public void invokeLiveOpenApi(String appId, JSONObject params, final LiveOpenApiCallback callback) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1469430oEU interfaceC1469430oEU = this.openApiService;
        if (interfaceC1469430oEU != null) {
            interfaceC1469430oEU.LIZLLL(appId, params, new InterfaceC1474210oMC() { // from class: X.0oES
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
}
