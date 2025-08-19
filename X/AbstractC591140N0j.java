package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.mall.homepage.multitab.service.ECMultiTabService;
import com.bytedance.android.shopping.mall.homepage.pendant.anchor.AnchorPendantManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.jsb.ECMallSkinInfoBridge;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0N0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC591140N0j extends QFragmentPresenter {
    public C592500N5p a;
    public final long b;
    public Disposable c;

    public final String LLJL() {
        return LLJLIL().al1();
    }

    public final C592500N5p LLJLIL() {
        C592500N5p c592500N5p = this.a;
        if (c592500N5p != null) {
            return c592500N5p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final Map<String, String> LLJLILLLLZIIL() {
        MixedMallPreloadUtil.LIZ.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to("na_offline_version", String.valueOf(MixedMallPreloadUtil.LJIIJJI)), TuplesKt.to("na_page_name", LLJL()), TuplesKt.to("is_mall_multi_tab", ProfileManager.VERSION));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC591140N0j(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    public final Map<String, IDLXBridgeMethod> LLJJL(final ECLynxCard lynxCard) {
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        final C592500N5p c592500N5pLLJLIL = LLJLIL();
        final C592500N5p c592500N5pLLJLIL2 = LLJLIL();
        final C592500N5p c592500N5pLLJLIL3 = LLJLIL();
        final C592500N5p c592500N5pLLJLIL4 = LLJLIL();
        final C592500N5p c592500N5pLLJLIL5 = LLJLIL();
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec.lynxCardSetData", new C584970MqC(lynxCard)), TuplesKt.to("ec.updateGlobalProps", new C0N0J(lynxCard) { // from class: X.0MqQ
            public final IECLynxCard d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.updateGlobalProps");
                Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
                this.d = lynxCard;
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Map<String, ? extends Object> map;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("params");
                if ((obj instanceof Map) && (map = (Map) obj) != null) {
                    this.d.updateGlobalPropsByIncrement(map);
                }
                return TuplesKt.to(Boolean.TRUE, "success");
            }
        }), TuplesKt.to("ec.tabDidChanged", new C0N0J(c592500N5pLLJLIL) { // from class: X.0N0o
            public final C592500N5p d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.tabDidChanged");
                Intrinsics.checkNotNullParameter(c592500N5pLLJLIL, "viewModel");
                this.d = c592500N5pLLJLIL;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
            @Override // X.C0N0J
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZIZ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9, java.util.Map<java.lang.String, java.lang.Object> r10) {
                /*
                    r7 = this;
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "currentTab"
                    java.lang.Object r2 = r9.get(r0)
                    boolean r0 = r2 instanceof java.util.Map
                    r1 = 0
                    if (r0 == 0) goto L8c
                    java.util.Map r2 = (java.util.Map) r2
                    if (r2 == 0) goto L8c
                    boolean r0 = r2.isEmpty()
                    if (r0 != 0) goto L8c
                    java.lang.String r0 = "tabId"
                    java.lang.Object r3 = r2.get(r0)
                    boolean r0 = r3 instanceof java.lang.String
                    if (r0 == 0) goto L81
                    java.lang.String r3 = (java.lang.String) r3
                L30:
                    java.lang.String r0 = "tabClickTime"
                    java.lang.Object r6 = r9.get(r0)
                    boolean r0 = r6 instanceof java.lang.Long
                    if (r0 == 0) goto L57
                    java.lang.Long r6 = (java.lang.Long) r6
                    if (r6 == 0) goto L57
                    long r4 = r6.longValue()
                    r1 = 0
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L57
                    if (r3 == 0) goto L83
                    int r0 = r3.length()
                    if (r0 == 0) goto L59
                    X.0N5p r0 = r7.d
                    java.util.Map<java.lang.String, java.lang.Long> r0 = r0.g
                    r0.put(r3, r6)
                L57:
                    if (r3 == 0) goto L83
                L59:
                    int r0 = r3.length()
                    if (r0 == 0) goto L83
                    android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
                    android.os.Looper r0 = android.os.Looper.myLooper()
                    if (r1 != r0) goto L79
                    X.0N5p r0 = r7.d
                    androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.f1821m
                    r0.setValue(r3)
                L70:
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    java.lang.String r0 = "success"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L79:
                    X.0N5p r0 = r7.d
                    androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.f1821m
                    r0.postValue(r3)
                    goto L70
                L81:
                    r3 = r1
                    goto L30
                L83:
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    java.lang.String r0 = "tabId is null."
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                L8c:
                    java.lang.Boolean r1 = java.lang.Boolean.FALSE
                    java.lang.String r0 = "currentTab is null."
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C591190N0o.LIZIZ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
            }
        }), TuplesKt.to("ec.mallGetCardPosition", new C0N0J(c592500N5pLLJLIL2) { // from class: X.0N0W
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.mallGetCardPosition");
                Intrinsics.checkNotNullParameter(c592500N5pLLJLIL2, "viewModel");
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return TuplesKt.to(Boolean.TRUE, "success");
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C0N0J, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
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
                    LIZJ(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N0W> r0 = X.C0N0W.class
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
                    java.lang.String r1 = "c.s.a.u.aw.com2.sd.ma.mul.js.ECMultiTabGetPositionBridge"
                    java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_multitab_jsb_ECMultiTabGetPositionBridge_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    LIZJ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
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
                throw new UnsupportedOperationException("Method not decompiled: X.C0N0W.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }

            public static void LIZJ(IBDXBridgeContext bridgeContext, Map params, IDLXBridgeMethod.Callback callback) {
                LinkedHashMap linkedHashMap;
                String str;
                LynxView lynxView;
                int iIntValue;
                float f;
                float f2;
                Integer num;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("code", 0);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("err_message", "params is empty");
                    linkedHashMap.put("data", linkedHashMap2);
                } else {
                    linkedHashMap = new LinkedHashMap();
                    Object obj = params.get("elementName");
                    View viewFindViewByName = null;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    View engineView = bridgeContext.getEngineView();
                    if (engineView instanceof LynxView) {
                        lynxView = (LynxView) engineView;
                    } else {
                        lynxView = null;
                    }
                    if (str != null && str.length() != 0 && lynxView != null) {
                        viewFindViewByName = lynxView.findViewByName(str);
                    }
                    float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
                    if (f3 > 0.0f && viewFindViewByName != null) {
                        Object obj2 = params.get("coordinate");
                        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByName, iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int width = viewFindViewByName.getWidth() + i;
                        int height = viewFindViewByName.getHeight() + i2;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        float f4 = i / f3;
                        linkedHashMap3.put("left", String.valueOf(f4));
                        float f5 = i2 / f3;
                        linkedHashMap3.put("top", String.valueOf(f5));
                        float f6 = width / f3;
                        linkedHashMap3.put("right", String.valueOf(f6));
                        float f7 = height / f3;
                        linkedHashMap3.put("bottom", String.valueOf(f7));
                        linkedHashMap.put("code", 1);
                        if (iIntValue != 0) {
                            int[] iArr2 = new int[2];
                            View engineView2 = bridgeContext.getEngineView();
                            if (engineView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(engineView2, iArr2);
                                f2 = iArr2[0] / f3;
                                f = iArr2[1] / f3;
                            } else {
                                f = 0.0f;
                                f2 = 0.0f;
                            }
                            linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("left", String.valueOf(f4 - f2));
                            linkedHashMap3.put("top", String.valueOf(f5 - f));
                            linkedHashMap3.put("right", String.valueOf(f6 - f2));
                            linkedHashMap3.put("bottom", String.valueOf(f7 - f));
                        }
                        linkedHashMap.put("data", linkedHashMap3);
                    } else {
                        linkedHashMap.put("code", 1);
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put("err_message", "can't find view");
                        linkedHashMap.put("data", linkedHashMap4);
                    }
                }
                callback.invoke(linkedHashMap);
            }
        }), TuplesKt.to("ec.mallOpenSchema", new C0N0J() { // from class: X.0N0s
            static {
                Reflection.getOrCreateKotlinClass(C591230N0s.class).getSimpleName();
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                ActivityResultCaller activityResultCallerL;
                Fragment fragmentL;
                String str;
                String strLIZ;
                View view;
                Context context;
                IECNativeHomeHost iECNativeHomeHost;
                Pair<Boolean, String> pairLLLZIL;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    activityResultCallerL = interfaceC592420N5hLJ.L();
                } else {
                    activityResultCallerL = null;
                }
                if (!(activityResultCallerL instanceof IECNativeHomeHost) || (iECNativeHomeHost = (IECNativeHomeHost) activityResultCallerL) == null || (pairLLLZIL = iECNativeHomeHost.LLLZIL("ec.mallOpenSchema", bridgeContext, params, result)) == null) {
                    InterfaceC592420N5h interfaceC592420N5hLJ2 = EzMallMultiTab.LJ();
                    if (interfaceC592420N5hLJ2 != null) {
                        fragmentL = interfaceC592420N5hLJ2.L();
                    } else {
                        fragmentL = null;
                    }
                    Object obj = params.get("btm");
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (str != null && str.length() != 0 && fragmentL != null && !BtmSDK.INSTANCE.useV2Api()) {
                        C0NFK.LIZ.getClass();
                        C0NFK.LIZJ(fragmentL, params, true);
                    }
                    Object obj2 = params.get("schema");
                    if ((obj2 instanceof String) && (strLIZ = (String) obj2) != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                        if (fragmentL != null) {
                            view = fragmentL.getView();
                        } else {
                            view = null;
                        }
                        if (BtmSDK.INSTANCE.useV2Api() && view != null) {
                            C0N2Y c0n2y = C0N2Y.LIZ;
                            PageFinder pageFinderVia = PageFinder.via(view);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            Context context2 = view.getContext();
                            c0n2y.getClass();
                            strLIZ = C0N2Y.LIZ(strLIZ, params, pageFinderVia, context2, false);
                        }
                        C0N30 c0n30 = C0N30.LIZIZ;
                        if (fragmentL != null) {
                            context = fragmentL.getContext();
                        } else {
                            context = null;
                        }
                        c0n30.LIZIZ(context, strLIZ, null);
                        return TuplesKt.to(Boolean.TRUE, "success");
                    }
                    return TuplesKt.to(Boolean.FALSE, "schema is null or blank");
                }
                return pairLLLZIL;
            }
        }), TuplesKt.to("ec.mall.anchor_pendant_show", new C0N0J() { // from class: X.0Mx6
            public final List<String> d = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"margin_left", "margin_top", "margin_right", "margin_bottom"});

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                try {
                    return LIZJ(bridgeContext, params, result);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.js.ecm40", "hcal", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "ECMultiTabAnchorPendantShowBridge error, message: " + e.getMessage());
                    return TuplesKt.to(Boolean.FALSE, "some errors occurred, message: " + e.getMessage() + ", throwable: " + e);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:124:0x01f8  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x01fa  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final kotlin.Pair<java.lang.Boolean, java.lang.String> LIZJ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r27, java.util.Map<java.lang.String, ? extends java.lang.Object> r28, java.util.Map<java.lang.String, java.lang.Object> r29) {
                /*
                    Method dump skipped, instructions count: 537
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C589250Mx6.LIZJ(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, java.util.Map):kotlin.Pair");
            }
        }), TuplesKt.to("ec.mall.anchor_pendant_dismiss", new C0N0J() { // from class: X.0Mx7
            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String str;
                InterfaceC589270Mx8 interfaceC589270Mx8;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                EzMallMultiTab.INSTANCE.getClass();
                LifecycleOwner lifecycleOwner = EzMallMultiTab.LIZ;
                AnchorPendantManager anchorPendantManagerC3 = null;
                if (lifecycleOwner != null && (interfaceC589270Mx8 = (InterfaceC589270Mx8) ECMultiTabService.LIZ().get(InterfaceC589270Mx8.class, lifecycleOwner)) != null) {
                    anchorPendantManagerC3 = interfaceC589270Mx8.c3();
                }
                if ((anchorPendantManagerC3 instanceof AnchorPendantManager) && anchorPendantManagerC3 != null) {
                    Object obj = params.get("container_id");
                    if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                        if (Intrinsics.areEqual(str, "self")) {
                            View engineView = bridgeContext.getEngineView();
                            if (engineView != null) {
                                anchorPendantManagerC3.LIZLLL(engineView);
                            }
                            return TuplesKt.to(Boolean.TRUE, "success");
                        }
                        anchorPendantManagerC3.LIZJ(str, true);
                        return TuplesKt.to(Boolean.TRUE, "success");
                    }
                    return TuplesKt.to(Boolean.FALSE, "container_id is null or empty");
                }
                return TuplesKt.to(Boolean.TRUE, "anchorPendantManager not ready");
            }
        }), TuplesKt.to("ec.mallBatchReport", new C0N0J(c592500N5pLLJLIL3) { // from class: X.0N0v
            public final C592500N5p d;

            static {
                Reflection.getOrCreateKotlinClass(C591260N0v.class).getSimpleName();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.mallBatchReport");
                Intrinsics.checkNotNullParameter(c592500N5pLLJLIL3, "viewModel");
                this.d = c592500N5pLLJLIL3;
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                ActivityResultCaller activityResultCallerL;
                Fragment fragmentL;
                List<Map> list;
                String str;
                Map map;
                String str2;
                IECNativeHomeHost iECNativeHomeHost;
                Pair<Boolean, String> pairLLLZIL;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    activityResultCallerL = interfaceC592420N5hLJ.L();
                } else {
                    activityResultCallerL = null;
                }
                if (!(activityResultCallerL instanceof IECNativeHomeHost) || (iECNativeHomeHost = (IECNativeHomeHost) activityResultCallerL) == null || (pairLLLZIL = iECNativeHomeHost.LLLZIL("ec.mallBatchReport", bridgeContext, params, result)) == null) {
                    InterfaceC592420N5h interfaceC592420N5hLJ2 = EzMallMultiTab.LJ();
                    if (interfaceC592420N5hLJ2 != null && (fragmentL = interfaceC592420N5hLJ2.L()) != null) {
                        Object obj = params.get("list");
                        if ((obj instanceof List) && (list = (List) obj) != null) {
                            for (Map map2 : list) {
                                Object obj2 = map2.get("eventName");
                                if (obj2 instanceof String) {
                                    str = (String) obj2;
                                } else {
                                    str = null;
                                }
                                Object obj3 = map2.get("params");
                                if (obj3 instanceof Map) {
                                    map = (Map) obj3;
                                } else {
                                    map = null;
                                }
                                Object obj4 = map2.get("btm");
                                if (obj4 instanceof String) {
                                    str2 = (String) obj4;
                                } else {
                                    str2 = null;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (str != null && map != null) {
                                    if (str2 != null && str2.length() != 0) {
                                        C0NFK.LIZ.getClass();
                                        linkedHashMap.putAll(C0NFK.LIZJ(fragmentL, map2, false));
                                    }
                                    Map<String, String> map3 = this.d.a.LIZ.LIZIZ;
                                    if (map3 != null) {
                                        linkedHashMap.putAll(map3);
                                    }
                                    linkedHashMap.putAll(map);
                                    this.d.a.LIZ.LIZJ(str, null, null, linkedHashMap);
                                }
                            }
                        }
                        return TuplesKt.to(Boolean.TRUE, "success");
                    }
                    return TuplesKt.to(Boolean.FALSE, "current fragment is nil.");
                }
                return pairLLLZIL;
            }
        }), TuplesKt.to("ec.mallReport", new C0N0J(c592500N5pLLJLIL4) { // from class: X.0N0w
            public final C592500N5p d;

            static {
                Reflection.getOrCreateKotlinClass(C591270N0w.class).getSimpleName();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.mallReport");
                Intrinsics.checkNotNullParameter(c592500N5pLLJLIL4, "viewModel");
                this.d = c592500N5pLLJLIL4;
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Fragment fragmentL;
                Fragment fragmentL2;
                String str;
                Map map;
                String str2;
                IECNativeHomeHost iECNativeHomeHost;
                Pair<Boolean, String> pairLLLZIL;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    fragmentL = interfaceC592420N5hLJ.L();
                } else {
                    fragmentL = null;
                }
                if (!(fragmentL instanceof IECNativeHomeHost) || (iECNativeHomeHost = (IECNativeHomeHost) fragmentL) == null || !fragmentL.isAdded() || (pairLLLZIL = iECNativeHomeHost.LLLZIL("ec.mallReport", bridgeContext, params, result)) == null) {
                    InterfaceC592420N5h interfaceC592420N5hLJ2 = EzMallMultiTab.LJ();
                    if (interfaceC592420N5hLJ2 != null && (fragmentL2 = interfaceC592420N5hLJ2.L()) != null) {
                        Object obj = params.get("eventName");
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        Object obj2 = params.get("params");
                        if (obj2 instanceof Map) {
                            map = (Map) obj2;
                        } else {
                            map = null;
                        }
                        Object obj3 = params.get("btm");
                        if (obj3 instanceof String) {
                            str2 = (String) obj3;
                        } else {
                            str2 = null;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (str != null && map != null) {
                            if (str2 != null && str2.length() != 0) {
                                C0NFK.LIZ.getClass();
                                linkedHashMap.putAll(C0NFK.LIZJ(fragmentL2, params, false));
                            }
                            linkedHashMap.putAll(map);
                            Map<String, String> map2 = this.d.a.LIZ.LIZIZ;
                            if (map2 != null) {
                                linkedHashMap.putAll(map2);
                            }
                            this.d.a.LIZ.LIZJ(str, null, null, linkedHashMap);
                            return TuplesKt.to(Boolean.TRUE, "success");
                        }
                        return TuplesKt.to(Boolean.FALSE, "eventName or params is nil.");
                    }
                    return TuplesKt.to(Boolean.FALSE, "current fragment is nil.");
                }
                return pairLLLZIL;
            }
        }), TuplesKt.to("ec.saveDataToStorage", new C0N0J() { // from class: X.0N0u
            static {
                Reflection.getOrCreateKotlinClass(C591250N0u.class).getSimpleName();
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                String jSONString;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj = params.get("key");
                Object obj2 = params.get("value");
                if (obj2 != null) {
                    jSONString = ECHybridGsonUtilKt.toJSONString(obj2);
                } else {
                    jSONString = null;
                }
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if ((obj instanceof String) && jSONString != null && ownerActivity != null) {
                    String str = (String) obj;
                    C0NHX.LIZ.putString(str, jSONString);
                    C583750MoE.LJI(ownerActivity, str, jSONString);
                    return TuplesKt.to(Boolean.TRUE, "success");
                }
                return TuplesKt.to(Boolean.FALSE, "fail");
            }
        }), TuplesKt.to("ec.mallSkinInfo", new ECMallSkinInfoBridge(LLJLIL())), TuplesKt.to("ec.mall.updateTabInfo", new C0N0J(c592500N5pLLJLIL5) { // from class: X.0N0t
            public final C592500N5p d;

            static {
                Reflection.getOrCreateKotlinClass(C591240N0t.class).getSimpleName();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("ec.mall.updateTabInfo");
                Intrinsics.checkNotNullParameter(c592500N5pLLJLIL5, "viewModel");
                this.d = c592500N5pLLJLIL5;
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Map map;
                Object obj;
                String str;
                Object obj2;
                Map map2;
                Map map3;
                Map map4;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                Object obj3 = params.get("tabInfo");
                if ((obj3 instanceof Map) && (map = (Map) obj3) != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        if (str2.length() > 0) {
                            Object value = entry.getValue();
                            if ((value instanceof Map) && (map4 = (Map) value) != null) {
                                obj = map4.get("schema");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            Object value2 = entry.getValue();
                            if ((value2 instanceof Map) && (map3 = (Map) value2) != null) {
                                obj2 = map3.get("extra_tracker_params");
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof Map) {
                                map2 = (Map) obj2;
                            } else {
                                map2 = null;
                            }
                            this.d.q.put(str2, new C592580N5x(null, null, null, str, null, map2, 15));
                        }
                    }
                }
                return TuplesKt.to(Boolean.TRUE, "success.");
            }
        }));
    }
}
