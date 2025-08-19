package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomMethod;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetUserProfileMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PIS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PIS {
    public static volatile boolean LIZ;
    public static final Map<String, BaseStatefulMethod.Provider> LIZIZ = new LinkedHashMap();
    public static final Map<String, BaseStatelessMethod<?, ?>> LIZJ = new LinkedHashMap();

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        Map<String, BaseStatefulMethod.Provider> map = LIZIZ;
        ((LinkedHashMap) map).clear();
        ((LinkedHashMap) LIZJ).clear();
        map.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("registerGamePromoteDownload", new BaseStatefulMethod.Provider() { // from class: X.0PIt
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C19643711ma();
            }
        }), TuplesKt.to("giftPackReserveButtonClick", new BaseStatefulMethod.Provider() { // from class: X.0PIW
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C12ZK();
            }
        }), TuplesKt.to("bindTencentGameRole", new BaseStatefulMethod.Provider() { // from class: X.0PIk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1HW7();
            }
        }), TuplesKt.to("cancelGamePromoteDownload", new BaseStatefulMethod.Provider() { // from class: X.0PEQ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PEN();
            }
        }), TuplesKt.to("gameCpAnchorPrivacy", new BaseStatefulMethod.Provider() { // from class: X.0PIQ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PIO();
            }
        }), TuplesKt.to("gamecpAttribution", new BaseStatefulMethod.Provider() { // from class: X.0PIl
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C19646111my();
            }
        }), TuplesKt.to("gamecpDataConnection", new BaseStatefulMethod.Provider() { // from class: X.0PIn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PK5();
            }
        }), TuplesKt.to("openExternalBrowser", new BaseStatefulMethod.Provider() { // from class: X.0PFJ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PFG();
            }
        }), TuplesKt.to("gameCpOpenGame", new BaseStatefulMethod.Provider() { // from class: X.0PIq
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJW();
            }
        }), TuplesKt.to("openHeliumGame", new BaseStatefulMethod.Provider() { // from class: X.0PIa
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJN();
            }
        }), TuplesKt.to("openInteractGame", new BaseStatefulMethod.Provider() { // from class: X.0PFZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PFW();
            }
        }), TuplesKt.to("openGameCPPhotoAlbum", new BaseStatefulMethod.Provider() { // from class: X.0PIc
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C647150PJu();
            }
        }), TuplesKt.to("preloadHeliumGame", new BaseStatefulMethod.Provider() { // from class: X.0PFF
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PFC();
            }
        }), TuplesKt.to("preloadInteractGame", new BaseStatefulMethod.Provider() { // from class: X.0PIh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJS();
            }
        }), TuplesKt.to("uploadGameCPImage", new BaseStatefulMethod.Provider() { // from class: X.0PIj
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C647070PJm();
            }
        }), TuplesKt.to("gamePromoteAutoDownload", new BaseStatefulMethod.Provider() { // from class: X.0PFO
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PFM();
            }
        }), TuplesKt.to("gamePromoteReserve", new BaseStatefulMethod.Provider() { // from class: X.0PIo
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C12ZG();
            }
        }), TuplesKt.to("gamePromoteSendAdEvent", new BaseStatefulMethod.Provider() { // from class: X.0PIp
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C12ZQ();
            }
        }), TuplesKt.to("getGameCPReceivedGift", new BaseStatefulMethod.Provider() { // from class: X.0PIr
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJK();
            }
        }), TuplesKt.to("getGameCPReserveStatus", new BaseStatefulMethod.Provider() { // from class: X.0PEY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PED();
            }
        }), TuplesKt.to("gamecpGetPreloadData", new BaseStatefulMethod.Provider() { // from class: X.0PIu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C188L();
            }
        }), TuplesKt.to("isGameCPAppInstalled", new BaseStatefulMethod.Provider() { // from class: X.0PH4
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PH1();
            }
        }), TuplesKt.to("gamecpLoadFeedsFlow", new BaseStatefulMethod.Provider() { // from class: X.0PIz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C19716111yG();
            }
        }), TuplesKt.to("gamecpLoadingDialog", new BaseStatefulMethod.Provider() { // from class: X.0PJ1
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PLC();
            }
        }), TuplesKt.to("openAudienceGamePromoteDetail", new BaseStatefulMethod.Provider() { // from class: X.0PJ2
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PLA();
            }
        }), TuplesKt.to("gamecpOpenAwemeDetail", new BaseStatefulMethod.Provider() { // from class: X.0PJ3
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C19716011yF();
            }
        }), TuplesKt.to("openGameRankPromotePanel", new BaseStatefulMethod.Provider() { // from class: X.0PGn
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646280PGl();
            }
        }), TuplesKt.to("performGamePromoteDownloadAction", new BaseStatefulMethod.Provider() { // from class: X.0PEu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645820PEr();
            }
        }), TuplesKt.to("showTencentBindPage", new BaseStatefulMethod.Provider() { // from class: X.0PJ5
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1HWA();
            }
        }), TuplesKt.to("unRegisterGamePromoteDownload", new BaseStatefulMethod.Provider() { // from class: X.0PEM
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PEJ();
            }
        }), TuplesKt.to("getGameCPLiveCommonTrackContext", new BaseStatefulMethod.Provider() { // from class: X.0PIX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C197496128t();
            }
        }), TuplesKt.to("reportGameCPViewTrackEvent", new BaseStatefulMethod.Provider() { // from class: X.0PGu
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646340PGr();
            }
        }), TuplesKt.to("openLiveMiniPlay", new BaseStatefulMethod.Provider() { // from class: X.0PFf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645930PFc();
            }
        }), TuplesKt.to("getHijackDeviceInfo", new BaseStatefulMethod.Provider() { // from class: X.0PIZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJ7();
            }
        }), TuplesKt.to("gamecpPreviewImages", new BaseStatefulMethod.Provider() { // from class: X.0PH0
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646380PGv();
            }
        }), TuplesKt.to("checkGameCPPropConsentPrivacy", new BaseStatefulMethod.Provider() { // from class: X.0PIb
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C12EB();
            }
        }), TuplesKt.to("popGameCPTuringVerifyView", new BaseStatefulMethod.Provider() { // from class: X.0PId
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C12NE();
            }
        }), TuplesKt.to("getGameCPCurrentExplainPropInfo", new BaseStatefulMethod.Provider() { // from class: X.0PIf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PK3();
            }
        }), TuplesKt.to("gamecpShowLiveFloatWindow", new BaseStatefulMethod.Provider() { // from class: X.0PIi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C19645611mt();
            }
        }), TuplesKt.to("createGameRoom", new BaseStatefulMethod.Provider() { // from class: X.0PIm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new CreateGameRoomMethod();
            }
        }), TuplesKt.to("performXPlayPreCheck", new BaseStatefulMethod.Provider() { // from class: X.0PIH
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PIE();
            }
        }), TuplesKt.to("getGameCPDetailPageNodeData", new BaseStatefulMethod.Provider() { // from class: X.0PEm
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645730PEi();
            }
        }), TuplesKt.to("getGameCPReserveStatus", new BaseStatefulMethod.Provider() { // from class: X.0PEX
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PED();
            }
        }), TuplesKt.to("getGameCPReceivedGift", new BaseStatefulMethod.Provider() { // from class: X.0PIs
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PJK();
            }
        }), TuplesKt.to("openXPlayRealNameAuth", new BaseStatefulMethod.Provider() { // from class: X.0PIV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C120A();
            }
        }), TuplesKt.to("game.getGeckoInfo", new BaseStatefulMethod.Provider() { // from class: X.0PIv
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646910PIw();
            }
        }), TuplesKt.to("registerGameResourceDownload", new BaseStatefulMethod.Provider() { // from class: X.0PEh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PEZ();
            }
        }), TuplesKt.to("performGameResourceDownloadAction", new BaseStatefulMethod.Provider() { // from class: X.0PJ0
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C646990PJe();
            }
        }), TuplesKt.to("unSubscribeResourceDownload", new BaseStatefulMethod.Provider() { // from class: X.0PEg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645680PEd();
            }
        }), TuplesKt.to("openEvaluationPublishView", new BaseStatefulMethod.Provider() { // from class: X.0PES
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PER();
            }
        }), TuplesKt.to("getInstalledAppInfo", new BaseStatefulMethod.Provider() { // from class: X.0PJ4
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1412960mlP();
            }
        }), TuplesKt.to("game.getClientSetting", new BaseStatefulMethod.Provider() { // from class: X.0PDr
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645540PDp();
            }
        }), TuplesKt.to("game.closeGameDetail", new BaseStatefulMethod.Provider() { // from class: X.0PIN
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PIK();
            }
        }), TuplesKt.to("game.getToolbarData", new BaseStatefulMethod.Provider() { // from class: X.0PFk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645970PFg();
            }
        }), TuplesKt.to("game.getUserProfile", new BaseStatefulMethod.Provider() { // from class: X.0PIY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new GameGetUserProfileMethod();
            }
        }), TuplesKt.to("game.preloadImage", new BaseStatefulMethod.Provider() { // from class: X.0PEC
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PE9();
            }
        }), TuplesKt.to("game.showExplainCardLynxContainer", new BaseStatefulMethod.Provider() { // from class: X.0PEq
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C645780PEn();
            }
        }), TuplesKt.to("game.dismissExplainCardLynxContainer", new BaseStatefulMethod.Provider() { // from class: X.0PEW
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PET();
            }
        }), TuplesKt.to("game.getDownloadList", new BaseStatefulMethod.Provider() { // from class: X.0PEG
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PEF();
            }
        }), TuplesKt.to("game.getExplainCardEnterRoomData", new BaseStatefulMethod.Provider() { // from class: X.0PIe
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PKI();
            }
        }), TuplesKt.to("game.getExplainCardEnterData", new BaseStatefulMethod.Provider() { // from class: X.0PIg
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PKO();
            }
        }), TuplesKt.to("cg.registerTeamPlayRefundToast", new BaseStatefulMethod.Provider() { // from class: X.0PIJ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C0PIF();
            }
        })));
        HostProxy.getHostService().getBrowserService().LJLJL(new AbstractC1418470muI() { // from class: X.0PIT
            @Override // X.AbstractC1418470muI
            public final Map LIZ(C1418110mti manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return C0PIS.LIZIZ;
            }

            @Override // X.AbstractC1418470muI
            public final Map LIZIZ(C1418110mti manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return C0PIS.LIZJ;
            }
        });
    }
}
