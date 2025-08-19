package X;

import android.content.Context;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridECSdkService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.bytedance.android.shopping.api.mall.IECMallShareService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.feed.jsb.ECMallDrawToolItemToCenter;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment$pageStateHelper$1;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendant;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.android.shopping.mall.widget.MallToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAddressService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallShareService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0MrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585650MrI {
    public final C584940Mq9 LIZ;
    public final List<IDLXBridgeMethod> LIZIZ;

    /* JADX WARN: Type inference failed for: r0v27, types: [T, kotlin.Unit] */
    public C585650MrI(Context context, View view, ECMallFeed mallFeed, final InterfaceC582490MmC interfaceC582490MmC, final ECMallFragment$pageStateHelper$1 eCMallFragment$pageStateHelper$1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mallFeed, "mallFeed");
        final C584940Mq9 c584940Mq9 = new C584940Mq9(context, mallFeed);
        this.LIZ = c584940Mq9;
        List<IDLXBridgeMethod> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C0N0J() { // from class: X.0MqE
            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                IHybridECSdkService hybridECSdkService;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                JSONObject jSONObject = new JSONObject(params);
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
                    String strOptString = jSONObject.optString("eventName");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    hybridECSdkService.LIZIZ(strOptString, jSONObjectOptJSONObject);
                }
                return TuplesKt.to(Boolean.TRUE, null);
            }
        }, new C584880Mq3(c584940Mq9, view), new C0N07(c584940Mq9) { // from class: X.0Mpz
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.hideTaskBanner";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                IHybridECSdkService hybridECSdkService;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("containerID");
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                    if (iHybridHostServiceObtainECHostService != null && (hybridECSdkService = iHybridHostServiceObtainECHostService.getHybridECSdkService()) != null) {
                        hybridECSdkService.hideTaskBanner(str);
                        Pair<Boolean, String> pairLJFF = C0N07.LJFF(this);
                        if (pairLJFF != null) {
                            return pairLJFF;
                        }
                    }
                    return C0N07.LIZLLL("ECHostService or ECSdkService is null");
                }
                return C0N07.LIZLLL("containerID is null or empty");
            }
        }, new C584780Mpt(c584940Mq9), new C590770MzY(c584940Mq9, view), new C0N07(c584940Mq9) { // from class: X.0N0a
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "mall.deliveryRecord";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            public static Map LJII(String str) {
                return MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", str));
            }

            public static Map LJIIIIZZ(Map map) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("code", 1);
                linkedHashMap.put("msg", "success");
                if (map != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("deliveryInfo", jSONObject);
                        Result.m1866constructorimpl(linkedHashMap.put("data", linkedHashMap2));
                        return linkedHashMap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.js.ecm54", "sures", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return linkedHashMap;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N07, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                /*
                    r10 = this;
                    java.lang.String r7 = ""
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r8 = r0.getMethodName()
                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                    java.lang.String r1 = r0.LIZLLL()
                    r0 = 0
                    r2.setCurrentJsbUrl(r8, r1, r0)
                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                    boolean r0 = r5.enableJsbHook()
                    if (r0 != 0) goto L28
                    LJI(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N0a> r0 = X.C591050N0a.class
                    java.lang.String r6 = r0.getName()
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                    if (r0 == 0) goto L46
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L43
                    r9 = r7
                L43:
                    java.lang.String r7 = "webview"
                    goto L6f
                L46:
                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                    if (r1 != r0) goto L5e
                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                    if (r9 != 0) goto L5b
                    r9 = r7
                L5b:
                    java.lang.String r7 = "lynx"
                    goto L6f
                L5e:
                    r1 = r7
                    goto L71
                L60:
                    r4 = move-exception
                    r9 = r7
                    goto L64
                L63:
                    r4 = move-exception
                L64:
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.a.sh.ma.f.js.ecm54"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_feed_jsb_ECMallDeliveryRecordJsb_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    LJI(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L27
                    r5.removeJSBInfo()
                    return
                L87:
                    r1 = move-exception
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L91
                    r5.removeJSBInfo()
                L91:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C591050N0a.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            public static void LJI(IBDXBridgeContext bridgeContext, Map params, IDLXBridgeMethod.Callback callback) {
                MallDeliveryMonitor mallDeliveryMonitorLJ;
                String str;
                String str2;
                Map map;
                Boolean bool;
                boolean zBooleanValue;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                Map<String, Object> mapLIZLLL = null;
                if (iECNativeHomeServiceLJIILJJIL != null) {
                    mallDeliveryMonitorLJ = iECNativeHomeServiceLJIILJJIL.LJ();
                } else {
                    mallDeliveryMonitorLJ = null;
                }
                Object obj = params.get("actionType");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("sessionID");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (str != null && str2 != null) {
                    Object obj3 = params.get("deliveryRecord");
                    if (obj3 instanceof Map) {
                        map = (Map) obj3;
                    } else {
                        map = null;
                    }
                    switch (str.hashCode()) {
                        case -235365105:
                            if (str.equals("publish")) {
                                Object obj4 = params.get("isSuccess");
                                if (obj4 instanceof Boolean) {
                                    bool = (Boolean) obj4;
                                } else {
                                    bool = null;
                                }
                                if (map != null) {
                                    if (mallDeliveryMonitorLJ != null) {
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                        mallDeliveryMonitorLJ.LIZIZ(str2, map, zBooleanValue);
                                        mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                    }
                                } else if (mallDeliveryMonitorLJ != null) {
                                    mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                }
                                callback.invoke(LJIIIIZZ(mapLIZLLL));
                                return;
                            }
                            break;
                        case 96417:
                            if (str.equals("add")) {
                                if (map != null) {
                                    if (mallDeliveryMonitorLJ != null) {
                                        mallDeliveryMonitorLJ.LIZ(str2, map);
                                        mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                    }
                                } else if (mallDeliveryMonitorLJ != null) {
                                    mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                }
                                callback.invoke(LJIIIIZZ(mapLIZLLL));
                                return;
                            }
                            break;
                        case 102230:
                            if (str.equals(FetchV3Method.METHOD_GET)) {
                                if (mallDeliveryMonitorLJ != null) {
                                    mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                }
                                callback.invoke(LJIIIIZZ(mapLIZLLL));
                                return;
                            }
                            break;
                        case 1919834714:
                            if (str.equals("publishTTI")) {
                                if (map != null) {
                                    if (mallDeliveryMonitorLJ != null) {
                                        mallDeliveryMonitorLJ.LIZJ(str2, map);
                                        mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                    }
                                } else if (mallDeliveryMonitorLJ != null) {
                                    mapLIZLLL = mallDeliveryMonitorLJ.LIZLLL(str2);
                                }
                                callback.invoke(LJIIIIZZ(mapLIZLLL));
                                return;
                            }
                            break;
                    }
                    callback.invoke(LJII("actionType is not support"));
                    return;
                }
                callback.invoke(LJII("actionType or sessionId is null"));
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return TuplesKt.to(Boolean.TRUE, null);
            }
        });
        listMutableListOf.add(new C589240Mx5(c584940Mq9));
        listMutableListOf.add(new C585780MrV(c584940Mq9));
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrW
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.anchor_pendant_visibility_change";
            }

            public static void LJI(AnchorPendantManager anchorPendantManager, IBDXBridgeContext iBDXBridgeContext, boolean z, String containerID) {
                AnchorPendant anchorPendantLJII;
                int i = 0;
                if (Intrinsics.areEqual(containerID, "self")) {
                    View engineView = iBDXBridgeContext.getEngineView();
                    if (engineView != null && (anchorPendantLJII = anchorPendantManager.LJII(engineView)) != null) {
                        View view2 = anchorPendantLJII.e;
                        if (!z) {
                            i = 8;
                        }
                        view2.setVisibility(i);
                        return;
                    }
                    return;
                }
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                AnchorPendant anchorPendantLJFF = anchorPendantManager.LJFF(containerID);
                if (anchorPendantLJFF != null) {
                    View view3 = anchorPendantLJFF.e;
                    if (!z) {
                        i = 8;
                    }
                    view3.setVisibility(i);
                }
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                boolean zBooleanValue;
                Boolean bool;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("container_id");
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                    Object obj2 = params.get("visible");
                    if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    AnchorPendantManager anchorPendantManagerSz = mallJsbContext.LIZIZ.LIZIZ.Sz(false);
                    if (anchorPendantManagerSz != null) {
                        LJI(anchorPendantManagerSz, bridgeContext, zBooleanValue, str);
                    }
                    AnchorPendantManager anchorPendantManagerSz2 = mallJsbContext.LIZIZ.LIZIZ.Sz(true);
                    if (anchorPendantManagerSz2 != null) {
                        LJI(anchorPendantManagerSz2, bridgeContext, zBooleanValue, str);
                    }
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("container_id is null or empty");
            }
        });
        if (interfaceC582490MmC != null) {
            listMutableListOf.add(new C0N0J(interfaceC582490MmC, eCMallFragment$pageStateHelper$1) { // from class: X.0N14
                public final C0N15 d;
                public final AbstractC582470MmA e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("ec.popup_submit_task");
                    Intrinsics.checkNotNullParameter(interfaceC582490MmC, "manager");
                    this.d = interfaceC582490MmC;
                    this.e = eCMallFragment$pageStateHelper$1;
                }

                @Override // X.C0N0J
                public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                    boolean z;
                    AbstractC582470MmA abstractC582470MmA;
                    AbstractC582470MmA abstractC582470MmA2;
                    AbstractC582470MmA abstractC582470MmA3;
                    AbstractC582470MmA abstractC582470MmA4;
                    Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(result, "result");
                    JSONObject jSONObjectOptJSONObject = new JSONObject(params).optJSONObject("task_config");
                    if (jSONObjectOptJSONObject == null) {
                        return TuplesKt.to(Boolean.FALSE, "task_config is null");
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("popup_config");
                    if (jSONObjectOptJSONObject2 == null) {
                        return TuplesKt.to(Boolean.FALSE, "popup_config is null");
                    }
                    if (jSONObjectOptJSONObject2.optInt("use_global_life_cycle") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C0N2Q.LIZ.getClass();
                    C0N2L c0n2lLIZJ = C0N2Q.LIZJ(jSONObjectOptJSONObject);
                    C0N2V c0n2vLIZ = C0N2Q.LIZ(jSONObjectOptJSONObject2);
                    if (c0n2vLIZ == null) {
                        return TuplesKt.to(Boolean.FALSE, "unsupported type");
                    }
                    if (!c0n2lLIZJ.e || (!z ? !((abstractC582470MmA3 = this.e) == null || !abstractC582470MmA3.LIZ()) : !((abstractC582470MmA4 = this.e) == null || !abstractC582470MmA4.LIZIZ()))) {
                        if ((!c0n2lLIZJ.c && c0n2vLIZ.getType() != 2) || (!z ? !((abstractC582470MmA = this.e) == null || !abstractC582470MmA.LIZ()) : !((abstractC582470MmA2 = this.e) == null || !abstractC582470MmA2.LIZIZ()))) {
                            Pair pairLIZIZ = C0N2Q.LIZIZ(this.d, c0n2lLIZJ, c0n2vLIZ, null);
                            boolean zBooleanValue = ((Boolean) pairLIZIZ.getFirst()).booleanValue();
                            result.put("container_id", pairLIZIZ.getSecond());
                            return TuplesKt.to(Boolean.valueOf(zBooleanValue), null);
                        }
                        return TuplesKt.to(Boolean.FALSE, "page is not visible");
                    }
                    return TuplesKt.to(Boolean.FALSE, "mall_is_not_visible_now");
                }
            });
            listMutableListOf.add(new C585800MrX(interfaceC582490MmC, null));
        }
        listMutableListOf.add(new C0N0A(c584940Mq9) { // from class: X.0Ms9
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "share";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0MsO] */
            @Override // X.C0N0A
            public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
                IECMallShareService iECMallShareServiceLIZIZ;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallShareService.class, false);
                if (serviceFromMap != null) {
                    iECMallShareServiceLIZIZ = (IECMallShareService) serviceFromMap;
                } else {
                    iECMallShareServiceLIZIZ = ECMallShareService.LIZIZ();
                }
                if (iECMallShareServiceLIZIZ != 0) {
                    iECMallShareServiceLIZIZ.LIZ(mallJsbContext.LIZ, ECHybridGsonUtilKt.toJSONObject(params), new InterfaceC20691915rG() { // from class: X.0MsO
                        @Override // X.InterfaceC20691915rG
                        public final void onSuccess(JSONObject jSONObject) {
                            Map<String, ? extends Object> mapEmptyMap;
                            IDLXBridgeMethod.Callback callback2 = callback;
                            if (jSONObject == null || (mapEmptyMap = BtmExtKt.toMap(jSONObject)) == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            callback2.invoke(mapEmptyMap);
                        }

                        @Override // X.InterfaceC20691915rG
                        public final void onFailed(int i, String str, Object obj) {
                            callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("msg", str), TuplesKt.to("data", obj)));
                        }
                    });
                }
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrP
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mall.getMallVisible";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                boolean zDS;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    zDS = mallJsbContext.LIZIZ.LIZIZ.dS();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.js.ecm66", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                    zDS = false;
                }
                result.put("isVisible", Boolean.valueOf(zDS));
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MxB
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mall.showToast";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) throws Exception {
                int i;
                int iIntValue;
                int iIntValue2;
                Integer num;
                Integer num2;
                Integer num3;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get(MiPushMessage.KEY_CONTENT);
                if (obj instanceof String) {
                    String message = (String) obj;
                    int iIntValue3 = 0;
                    if (message != null && message.length() != 0) {
                        if (Intrinsics.areEqual(params.get("gravity"), "top")) {
                            i = 48;
                        } else {
                            i = 17;
                        }
                        Object obj2 = params.get("xOffset");
                        if ((obj2 instanceof Integer) && (num3 = (Integer) obj2) != null) {
                            iIntValue = num3.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Object obj3 = params.get("yOffset");
                        if ((obj3 instanceof Integer) && (num2 = (Integer) obj3) != null) {
                            iIntValue3 = num2.intValue();
                        }
                        Object obj4 = params.get("duration");
                        if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = 3000;
                        }
                        try {
                            C589310MxC c589310MxC = MallToast.Companion;
                            Context context2 = mallJsbContext.LIZ;
                            int iLIZLLL = C589700Mxp.LIZLLL(Integer.valueOf(iIntValue));
                            int iLIZLLL2 = C589700Mxp.LIZLLL(Integer.valueOf(iIntValue3));
                            c589310MxC.getClass();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(message, "message");
                            MallToast mallToast = new MallToast(context2);
                            mallToast.setShowOffset(iLIZLLL, iLIZLLL2);
                            mallToast.makeShow(message, iIntValue2, i);
                            return TuplesKt.to(Boolean.TRUE, "show toast success.");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.js.ECMallShowToastJSB", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                            if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
                                EnsureManager.ensureNotReachHere(e);
                                return TuplesKt.to(Boolean.FALSE, String.valueOf(e.getMessage()));
                            }
                            throw e;
                        }
                    }
                }
                return TuplesKt.to(Boolean.FALSE, "content is empty");
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0Mxw
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallLocalImageDisplayCheck";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "file://";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                boolean z;
                String str;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Context context2 = mallJsbContext.LIZ;
                if (context2 != null && ContextCompat.checkSelfPermission(context2, "android.permission.READ_EXTERNAL_STORAGE") == -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    result.put("canDisplayImage", Boolean.FALSE);
                    result.put("displayFailReason", "album_not_authorized");
                    return C0N07.LJFF(this);
                }
                Object obj = params.get("imageLocalPath");
                if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0 && new File(str).exists()) {
                    result.put("canDisplayImage", Boolean.TRUE);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.d);
                    sb.append(str);
                    result.put("imagePath", StringBuilderCache.release(sb));
                    return C0N07.LJFF(this);
                }
                result.put("canDisplayImage", Boolean.FALSE);
                result.put("displayFailReason", "picture_not_exist");
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrY
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ecGetAddress";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                JSONObject jSONObjectLIZIZ;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                boolean zOptBoolean = new JSONObject(params).optBoolean("need_detail", false);
                IECMallAddressService iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL();
                if (iECMallAddressServiceLIZLLL != null && (jSONObjectLIZIZ = iECMallAddressServiceLIZLLL.LIZIZ(bridgeContext.getEngineView(), !zOptBoolean)) != null) {
                    result.put("data", jSONObjectLIZIZ);
                    return C0N07.LJFF(this);
                }
                return C0N07.LIZLLL("address result is null");
            }
        });
        listMutableListOf.add(new C0N0A(c584940Mq9) { // from class: X.0Ms7
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ecSetAddress";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [X.0MsP] */
            @Override // X.C0N0A
            public final void LJ(IBDXBridgeContext bridgeContext, C584940Mq9 mallJsbContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JSONObject jSONObject = new JSONObject(params);
                boolean zOptBoolean = jSONObject.optBoolean("is_session");
                int iOptInt = jSONObject.optInt("source_type");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("address");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                IECMallAddressService iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL();
                if (iECMallAddressServiceLIZLLL != 0) {
                    iECMallAddressServiceLIZLLL.LIZJ(jSONObjectOptJSONObject, iOptInt, zOptBoolean, new InterfaceC2339631GbO() { // from class: X.0MsP
                        @Override // X.InterfaceC2339631GbO
                        public final void onSuccess(JSONObject jSONObject2) {
                            Map<String, ? extends Object> mapEmptyMap;
                            IDLXBridgeMethod.Callback callback2 = callback;
                            if (jSONObject2 == null || (mapEmptyMap = BtmExtKt.toMap(jSONObject2)) == null) {
                                mapEmptyMap = MapsKt__MapsKt.emptyMap();
                            }
                            callback2.invoke(mapEmptyMap);
                        }

                        @Override // X.InterfaceC2339631GbO
                        public final void onFailed(int i, String str) {
                            callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", Integer.valueOf(i)), TuplesKt.to("msg", str)));
                        }
                    });
                }
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrR
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallGetMallTabFrame";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            public final int LJI(int i) {
                return MathKt__MathJVMKt.roundToInt(i / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                HashMap map = new HashMap();
                map.put("x", 0);
                map.put("y", 0);
                map.put("width", 0);
                map.put("height", 0);
                Gson gson = new Gson();
                try {
                    View viewLLLLII = mallJsbContext.LIZIZ.LIZIZ.LLLLII();
                    if (viewLLLLII != null) {
                        int[] iArr = {0, 0};
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLLLLII, iArr);
                        map.put("x", Integer.valueOf(LJI(iArr[0])));
                        map.put("y", Integer.valueOf(LJI(iArr[1])));
                        map.put("width", Integer.valueOf(LJI(viewLLLLII.getWidth())));
                        map.put("height", Integer.valueOf(LJI(viewLLLLII.getHeight())));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.js.ecm26", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                }
                result.put("tabFrame", GsonProtectorUtils.toJson(gson, map));
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrS
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallGetTabFrame";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            public final int LJI(int i) {
                return MathKt__MathJVMKt.roundToInt(i / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("tabID");
                String str2 = null;
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                Object obj2 = params.get("tabPosition");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                }
                HashMap map = new HashMap();
                map.put("x", 0);
                map.put("y", 0);
                map.put("width", 0);
                map.put("height", 0);
                Gson gson = new Gson();
                try {
                    View viewJ0 = mallJsbContext.LIZIZ.LIZIZ.J0(str, str2);
                    if (viewJ0 != null) {
                        int[] iArr = {0, 0};
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewJ0, iArr);
                        map.put("x", Integer.valueOf(LJI(iArr[0])));
                        map.put("y", Integer.valueOf(LJI(iArr[1])));
                        map.put("width", Integer.valueOf(LJI(viewJ0.getWidth())));
                        map.put("height", Integer.valueOf(LJI(viewJ0.getHeight())));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.js.ecm63", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                }
                result.put("tabFrame", GsonProtectorUtils.toJson(gson, map));
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0Mq6
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallOpen2TabReplacePanel";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                mallJsbContext.LIZIZ.LIZIZ.L1();
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new ECMallDrawToolItemToCenter(c584940Mq9));
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0Mqf
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallOpenMarketing";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                result.put("pageId", mallJsbContext.LIZIZ.LIZIZ.fv(params));
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0N4r
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mallRequestShowResult";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                int iIntValue;
                Map mapEmptyMap;
                int i;
                Integer num;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("canShow");
                Object obj2 = null;
                if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 1;
                }
                Object obj3 = params.get("bizParams");
                if (!(obj3 instanceof Map) || (mapEmptyMap = (Map) obj3) == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Object obj4 = mapEmptyMap.get("plan");
                if (obj4 instanceof String) {
                    obj2 = obj4;
                }
                if (obj2 == null) {
                    obj2 = "default";
                }
                if (iIntValue == 0) {
                    if (Intrinsics.areEqual(obj2, "default")) {
                        i = 6;
                    } else {
                        i = 7;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                        jSONObject.put("plan", obj2);
                        jSONObject.put("status", i);
                        jSONObject.put("business_type", "shopping_product");
                        jSONObject.put("group_tag", "promote_consum");
                        jSONObject.put("type_tag", "Product_discounts");
                        Map<String, Object> map = C2076207y1.LIZ;
                        Object obj5 = ((LinkedHashMap) map).get("templateTag");
                        Object obj6 = "";
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        jSONObject.put("templateTag", obj5);
                        Object obj7 = ((LinkedHashMap) map).get("templateId");
                        if (obj7 == null) {
                            obj7 = "";
                        }
                        jSONObject.put("templateId", obj7);
                        Object obj8 = ((LinkedHashMap) map).get("pushType");
                        if (obj8 == null) {
                            obj8 = "";
                        }
                        jSONObject.put("pushType", obj8);
                        Object obj9 = ((LinkedHashMap) map).get("id");
                        if (obj9 == null) {
                            obj9 = "";
                        }
                        jSONObject.put("id", obj9);
                        Object obj10 = ((LinkedHashMap) map).get(MiPushMessage.KEY_TITLE);
                        if (obj10 == null) {
                            obj10 = "";
                        }
                        jSONObject.put(MiPushMessage.KEY_TITLE, obj10);
                        Object obj11 = ((LinkedHashMap) map).get("text");
                        if (obj11 == null) {
                            obj11 = "";
                        }
                        jSONObject.put("text", obj11);
                        Object obj12 = ((LinkedHashMap) map).get("openUrl");
                        if (obj12 == null) {
                            obj12 = "";
                        }
                        jSONObject.put("openUrl", obj12);
                        Object obj13 = ((LinkedHashMap) map).get("imageUrl");
                        if (obj13 == null) {
                            obj13 = "";
                        }
                        jSONObject.put("imageUrl", obj13);
                        Object obj14 = ((LinkedHashMap) map).get("groupId");
                        if (obj14 != null) {
                            obj6 = obj14;
                        }
                        jSONObject.put("groupId", obj6);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("iesec_mall_product_push_event", jSONObject, "com.bytedance.android.shopping.mall.homepage.jsb.ECMallPushMessage", "com.bytedance.android.shopping.mall.homepage.jsb.ECMallPushMessage", "handleCall", "(Lcom/bytedance/android/shopping/mall/jsb/ECMallJsbContext;Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;Ljava/util/Map;Ljava/util/Map;)Lkotlin/Pair;", "0");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.js.ecm43", "hcal", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrM
            public final String d;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return this.d;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
                this.d = "ec.mallShowUGPush";
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null) {
                    boolValueOf = Boolean.valueOf(iHybridHostServiceObtainECHostService.isInnerPushShowing());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    result.put("show", 1);
                } else {
                    result.put("show", 0);
                }
                return C0N07.LJFF(this);
            }
        });
        listMutableListOf.add(new C0N07(c584940Mq9) { // from class: X.0MrQ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final String getName() {
                return "ec.mall.control_popup_resource";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c584940Mq9);
                Intrinsics.checkNotNullParameter(c584940Mq9, "mallJsbContext");
            }

            @Override // X.C0N07
            public final Pair<Boolean, String> LJ(C584940Mq9 mallJsbContext, IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(mallJsbContext, "mallJsbContext");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("type");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Object obj2 = params.get("token");
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                if (Intrinsics.areEqual(obj, MiPushClient.COMMAND_REGISTER)) {
                    mallJsbContext.LIZIZ.LIZIZ.LLJJIJIL(obj2);
                } else if (Intrinsics.areEqual(obj, "cancel")) {
                    mallJsbContext.LIZIZ.LIZIZ.O2(obj2);
                }
                return TuplesKt.to(Boolean.TRUE, null);
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.LIZIZ = listMutableListOf;
    }
}
