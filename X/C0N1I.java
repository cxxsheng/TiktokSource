package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N1I extends BaseComponent {
    public static final Map<String, Map<String, Object>> LJIILJJIL = new LinkedHashMap();
    public final C0N1P LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public IECLynxCard LJIIJ;
    public CommonData.InstantRecommendData LJIIJJI;
    public final C591080N0d LJIIL;
    public final C591090N0e LJIILIIL;

    @Override // X.C0N1O
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0N1O
    public final boolean LIZLLL(C590980Mzt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.C0N1O
    public final void LJFF() {
    }

    @Override // X.C0N1O
    public final String getComponentName() {
        return "instant_recommend";
    }

    @Override // X.C0N1O
    public final View getView() {
        return this.LJIIIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0N0d] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0N0e] */
    public C0N1I(C0N1N c0n1n) {
        super(c0n1n);
        this.LJIIIIZZ = c0n1n;
        this.LJIIL = new C0N0J() { // from class: X.0N0d
            {
                super("ec.lynxCardGetDynamicData");
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                return TuplesKt.to(Boolean.TRUE, "success");
            }

            public final void LIZJ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, IDLXBridgeMethod.Callback callback) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("data", MapsKt__MapsKt.mapOf(TuplesKt.to("index", Integer.valueOf(this.d.LJIIIIZZ.index())), TuplesKt.to("section", Integer.valueOf(this.d.LJIIIIZZ.LIZIZ()))))));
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
                    r10.LIZJ(r11, r12, r13)
                L27:
                    return
                L28:
                    java.lang.Class<X.0N0d> r0 = X.C591080N0d.class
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
                    java.lang.String r1 = "c.b.a.sh.ma.ho.car.flexible.car4.pro14.com7.InstantRecommendComponent$dynamicData$1"
                    java.lang.String r0 = "com_bytedance_android_shopping_mall_homepage_card_flexible_cards_product_components_InstantRecommendComponent$dynamicData$1_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L6f:
                    r1 = r7
                    r7 = r9
                L71:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L7a
                    r5.collectJSBInfo(r7, r1, r8, r6)
                L7a:
                    r10.LIZJ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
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
                throw new UnsupportedOperationException("Method not decompiled: X.C591080N0d.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
            }
        };
        this.LJIILIIL = new C0N0J() { // from class: X.0N0e
            {
                super("ec.instantRecommendExtra");
            }

            @Override // X.C0N0J
            public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(result, "result");
                String strLIZ = this.d.LJIIIIZZ.LIZ();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : params.keySet()) {
                    Object obj2 = params.get(obj);
                    if (obj2 != null) {
                        linkedHashMap.put(obj, obj2);
                    }
                }
                C0N1I.LJIILJJIL.put(strLIZ, linkedHashMap);
                return TuplesKt.to(Boolean.TRUE, "success");
            }
        };
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        CommonData.InstantRecommendData instantRecommendData;
        CommonData.InstantRecommendData instantRecommendData2;
        String lynxSchema;
        boolean z;
        String lynxSchema2;
        String lynxData;
        CommonData.InstantRecommendData instantRecommendData3;
        String lynxSchema3;
        final ViewGroup viewGroup;
        super.updateData(obj);
        ECLynxCard eCLynxCardHp = null;
        if ((obj instanceof CommonData.InstantRecommendData) && (instantRecommendData = (CommonData.InstantRecommendData) obj) != null) {
            this.LJIIJJI = instantRecommendData;
            String lynxData2 = instantRecommendData.getLynxData();
            if (lynxData2 != null && lynxData2.length() != 0 && (instantRecommendData2 = this.LJIIJJI) != null && (lynxSchema = instantRecommendData2.getLynxSchema()) != null && lynxSchema.length() != 0) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C592000N3r c592000N3r = C592000N3r.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start handler instant recommend, data : ");
                CommonData.InstantRecommendData instantRecommendData4 = this.LJIIJJI;
                if (instantRecommendData4 != null && instantRecommendData4.getLynxData() != null) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(z);
                sb.append(", ");
                CommonData.InstantRecommendData instantRecommendData5 = this.LJIIJJI;
                if (instantRecommendData5 != null) {
                    lynxSchema2 = instantRecommendData5.getLynxSchema();
                } else {
                    lynxSchema2 = null;
                }
                sb.append(lynxSchema2);
                ECMallLogUtil.LIZLLL(c592000N3r, StringBuilderCache.release(sb));
                CommonData.InstantRecommendData instantRecommendData6 = this.LJIIJJI;
                if (instantRecommendData6 != null && (lynxData = instantRecommendData6.getLynxData()) != null && (instantRecommendData3 = this.LJIIJJI) != null && (lynxSchema3 = instantRecommendData3.getLynxSchema()) != null && (viewGroup = this.LJIIIZ) != null) {
                    viewGroup.setVisibility(0);
                    if (this.LJIIJ == null) {
                        C0N1J c0n1jLJJJJI = this.LJIIIIZZ.LJJJJI();
                        if (c0n1jLJJJJI != null) {
                            eCLynxCardHp = c0n1jLJJJJI.Hp(viewGroup, lynxSchema3, lynxData, (Map) ((LinkedHashMap) LJIILJJIL).get(this.LJIIIIZZ.LIZ()), new ViewGroup.LayoutParams(-1, -2), new IECLynxCardLifeCycle() { // from class: X.0N1H
                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onRealSuccess() {
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onDestroy() {
                                    IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onFirstScreen() {
                                    IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onLoadStart() {
                                    IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onRuntimeReady() {
                                    IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onLoadSuccess() {
                                    Integer appendMargin;
                                    ViewGroup.MarginLayoutParams marginLayoutParams;
                                    IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
                                    Lazy lazy2 = ECMallLogUtil.LIZ;
                                    ECMallLogUtil.LIZLLL(C592000N3r.LIZIZ, "handler instant recommend success");
                                    CommonData.InstantRecommendData instantRecommendData7 = this.a.LJIIJJI;
                                    if (instantRecommendData7 != null && (appendMargin = instantRecommendData7.getAppendMargin()) != null) {
                                        ViewGroup viewGroup2 = viewGroup;
                                        int iIntValue = appendMargin.intValue();
                                        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
                                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                            marginLayoutParams.setMargins(0, (int) UIUtils.dip2Px(viewGroup2.getContext(), iIntValue), 0, 0);
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void createViewDuration(long j) {
                                    IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onCreateKitViewEnd(long j) {
                                    IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onPreCreateView(boolean z2) {
                                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onReceivedError(LynxServiceError lynxServiceError) {
                                    IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onTimingSetup(Map<String, ? extends Object> map) {
                                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                                    IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                                    IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void useCache(String str) {
                                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onTransDataTime(long j, long j2) {
                                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                                }

                                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                                    Lazy lazy2 = ECMallLogUtil.LIZ;
                                    C592000N3r c592000N3r2 = C592000N3r.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("handler instant recommend error code: ");
                                    sb2.append(num);
                                    sb2.append(", msg: ");
                                    sb2.append(str);
                                    ECMallLogUtil.LIZLLL(c592000N3r2, StringBuilderCache.release(sb2));
                                }
                            }, MapsKt__MapsKt.mapOf(TuplesKt.to("ec.lynxCardGetDynamicData", this.LJIIL), TuplesKt.to("ec.instantRecommendExtra", this.LJIILIIL)));
                        }
                        this.LJIIJ = eCLynxCardHp;
                        return;
                    }
                    ECMallLogUtil.LIZLLL(c592000N3r, "handler instant recommend by update");
                    IECLynxCard iECLynxCard = this.LJIIJ;
                    if (iECLynxCard == null) {
                        return;
                    }
                    IECLynxCard.DefaultImpls.updateData$default(iECLynxCard, ECLynxUpdateParam.Companion.fromStringAndAppendMap(lynxData, (Map) ((LinkedHashMap) LJIILJJIL).get(this.LJIIIIZZ.LIZ())), false, 2, null);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.LJIIIZ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        LJIIIZ(parent, frameLayout, layoutItem.getParams(), layoutItem.getId());
        this.LJIIIZ = frameLayout;
        frameLayout.setVisibility(8);
        return frameLayout;
    }
}
