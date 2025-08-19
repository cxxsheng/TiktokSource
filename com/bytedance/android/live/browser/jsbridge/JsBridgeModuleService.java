package com.bytedance.android.live.browser.jsbridge;

import X.InterfaceC1421220myj;
import android.app.Activity;
import android.webkit.WebView;
import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.CallPhoneMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.DialogMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class JsBridgeModuleService implements IJsBridgeModuleService {
    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeModuleService
    public InterfaceC1421220myj createJsbridgeManager() {
        return new InterfaceC1421220myj() { // from class: X.0n6r
            @Override // X.InterfaceC1421220myj
            public final Map<String, BaseStatefulMethod.Provider> LIZ(final InterfaceC1413200mln interfaceC1413200mln, Activity activity, final JsBridge2 jsBridge2, final InterfaceC945780abt jsBridgeManager) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Map<String, BaseStatefulMethod.Provider> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6u
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        WebView webView;
                        JsBridge2 jsBridge22 = jsBridge2;
                        if (jsBridge22 != null) {
                            webView = jsBridge22.LIZIZ;
                        } else {
                            webView = null;
                        }
                        return new C1478470oT4(webView);
                    }
                }), TuplesKt.to("canIUse", new BaseStatefulMethod.Provider() { // from class: X.0mjh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1411890mjg(jsBridgeManager);
                    }
                }), TuplesKt.to("callPhone", new BaseStatefulMethod.Provider() { // from class: X.0n7G
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new CallPhoneMethod();
                    }
                }), TuplesKt.to("showLoading", new BaseStatefulMethod.Provider() { // from class: X.0Bt1
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C306400Bsx();
                    }
                }), TuplesKt.to("hideLoading", new BaseStatefulMethod.Provider() { // from class: X.0Bt3
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C306370Bsu();
                    }
                }), TuplesKt.to("makePhoneCall", new BaseStatefulMethod.Provider() { // from class: X.0n7H
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new CallPhoneMethod();
                    }
                }), TuplesKt.to("getContainerID", new BaseStatefulMethod.Provider() { // from class: X.0mll
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1413170mlk(interfaceC1413200mln);
                    }
                }), TuplesKt.to("imageToast", new BaseStatefulMethod.Provider() { // from class: X.0mgn
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410060mgj();
                    }
                }), TuplesKt.to("handleNotificationSettings", new BaseStatefulMethod.Provider() { // from class: X.0mrh
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1416830mre();
                    }
                }), TuplesKt.to("changePpeEnv", new BaseStatefulMethod.Provider() { // from class: X.0Bp3
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C303930Boy();
                    }
                }), TuplesKt.to("vibrate", new BaseStatefulMethod.Provider() { // from class: X.0n6H
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C07NF();
                    }
                }), TuplesKt.to("checkPermission", new BaseStatefulMethod.Provider() { // from class: X.0n73
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1427210n8O();
                    }
                }), TuplesKt.to("requestPermission", new BaseStatefulMethod.Provider() { // from class: X.0n75
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1427170n8K();
                    }
                }), TuplesKt.to("screenShotLocalTest", new BaseStatefulMethod.Provider() { // from class: X.0BmO
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C302280BmJ();
                    }
                }), TuplesKt.to("app.showModal", new BaseStatefulMethod.Provider() { // from class: X.0n6z
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AlertMethod();
                    }
                }), TuplesKt.to("showModal", new BaseStatefulMethod.Provider() { // from class: X.0n70
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AlertMethod();
                    }
                }), TuplesKt.to("showLeaveRoomDialog", new BaseStatefulMethod.Provider() { // from class: X.0n71
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1426630n7S();
                    }
                }), TuplesKt.to("dialog", new BaseStatefulMethod.Provider() { // from class: X.0myR
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new DialogMethod();
                    }
                }), TuplesKt.to("openCommentPanel", new BaseStatefulMethod.Provider() { // from class: X.0n77
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1578380r4D();
                    }
                }), TuplesKt.to("sendPublicScreenTextMessage", new BaseStatefulMethod.Provider() { // from class: X.0n79
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1426940n7x();
                    }
                }), TuplesKt.to(UGCMonitor.EVENT_COMMENT, new BaseStatefulMethod.Provider() { // from class: X.0n7B
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1578400r4F();
                    }
                }), TuplesKt.to("getAppInfo", new BaseStatefulMethod.Provider(jsBridge2) { // from class: X.0mzY
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1483550obG();
                    }
                }), TuplesKt.to("fetchPb", new BaseStatefulMethod.Provider() { // from class: X.0mzf
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1429540nC9();
                    }
                }), TuplesKt.to("fetch", new BaseStatefulMethod.Provider() { // from class: X.0n8U
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        WebView webView;
                        if (C1408440me7.LIZ.getValue().booleanValue()) {
                            return new FetchV3Method();
                        }
                        if (C1427280n8V.LIZ.getValue().booleanValue()) {
                            return new C1429510nC6();
                        }
                        JsBridge2 jsBridge22 = jsBridge2;
                        if (jsBridge22 != null) {
                            webView = jsBridge22.LIZIZ;
                        } else {
                            webView = null;
                        }
                        return new C1429530nC8(webView);
                    }
                }), TuplesKt.to("getStrategyFactor", new BaseStatefulMethod.Provider() { // from class: X.0n7D
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1439500nSD();
                    }
                }));
                if (C1425590n5m.LIZ.getValue().booleanValue()) {
                    mapMutableMapOf.put("setStorage", new BaseStatefulMethod.Provider() { // from class: X.0Bm6
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new C297720Bex();
                        }
                    });
                }
                C1421750mza.a.provideStatefulMethods(mapMutableMapOf);
                return mapMutableMapOf;
            }

            @Override // X.InterfaceC1421220myj
            public final Map<String, BaseStatelessMethod<?, ?>> LIZIZ(InterfaceC1413200mln interfaceC1413200mln, Activity activity, JsBridge2 jsBridge2, InterfaceC945780abt jsBridgeManager) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Map<String, BaseStatelessMethod<?, ?>> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("getStorage", new C297670Bes()), TuplesKt.to("removeStorage", new C297680Bet()), TuplesKt.to("webviewNavigation", new C1426970n80(jsBridge2.LIZIZ)), TuplesKt.to("toast", new C1422770n1E()), TuplesKt.to("close", new C1421150myc(activity)), TuplesKt.to("closeAndOpen", new C1421140myb(activity, null)), TuplesKt.to("handleSharedKv", new C296890Bdc()), TuplesKt.to("isTeenMode", new C1417560msp()), TuplesKt.to("sendMonitor", new C937440aOR()), TuplesKt.to("sendLogV1", new C1744406lb()), TuplesKt.to("reportADLog", new C930250aCq()), TuplesKt.to("setSideslip", new C1421680mzT(interfaceC1413200mln)), TuplesKt.to("pull_down_height", new C1426270n6s()), TuplesKt.to("dialogPullDownClose", new C1426540n7J()), TuplesKt.to("monitorLynx", new C1HF6()), TuplesKt.to("setBottomBannerVisibility", new C1426570n7M()));
                if (!C1425590n5m.LIZ.getValue().booleanValue()) {
                    mapMutableMapOf.put("setStorage", new C297700Bev());
                }
                return mapMutableMapOf;
            }
        };
    }
}
