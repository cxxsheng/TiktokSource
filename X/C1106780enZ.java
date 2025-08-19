package X;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0enZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106780enZ implements ByteXGenericLifecycleObserver {
    public static final C1106780enZ a = new C1106780enZ();

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public static void LIZ(FragmentActivity fragmentActivity) {
        C1ILO c1ilo = new C1ILO() { // from class: X.0ena
            @Override // X.C1ILO
            public final void e(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CampaignLogger.INSTANCE.e("CountDownTimerV2", msg);
            }

            @Override // X.C1ILO
            public final void i(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CampaignLogger.INSTANCE.i("CountDownTimerV2", msg);
            }

            @Override // X.C1ILO
            public final void d(String str, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CampaignLogger.INSTANCE.d(str, msg);
            }
        };
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C1ILO.class));
        if (obj != null && (obj instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C1ILO.class), c1ilo);
        C1106850eng c1106850eng = new C1106850eng(0);
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class));
        if (obj2 != null && (obj2 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj2).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1107740ep7.class), c1106850eng);
        InterfaceC1106530enA interfaceC1106530enA = new InterfaceC1106530enA() { // from class: X.03up
            @Override // X.InterfaceC1106530enA
            public final boolean LIZ() {
                return ComplianceServiceProvider.teenModeService().isTeenModeON();
            }

            @Override // X.InterfaceC1106530enA
            public final String getUserId() {
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                return curUserId;
            }

            @Override // X.InterfaceC1106530enA
            public final boolean isLogin() {
                return AccountProxyService.userService().isLogin();
            }
        };
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj3 != null && (obj3 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj3).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class), interfaceC1106530enA);
        InterfaceC1039503vC interfaceC1039503vC = new InterfaceC1039503vC() { // from class: X.0eq6
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v12, types: [T, android.os.BaseBundle] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.CharSequence, java.lang.Object, java.lang.String] */
            @Override // X.InterfaceC1039503vC
            public final void LIZ(Context context, String schemaOrigin, final String enterFrom, Map<String, String> map, final OpenResultCallback openResultCallback) {
                String str;
                String string;
                C1025390cgI c1025390cgI;
                String launchMode;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(schemaOrigin, "schemaOrigin");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = schemaOrigin;
                ?? schema = C1122690fDE.LIZIZ.LIZ(schemaOrigin, enterFrom);
                objectRef.element = schema;
                UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
                uGAllLinksManager.getClass();
                Intrinsics.checkNotNullParameter(schema, "schema");
                Object obj4 = null;
                if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "?", false, 2, (Object) null)) {
                    String strLIZLLL = uGAllLinksManager.LIZLLL((String) objectRef.element);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) objectRef.element);
                    sb.append(UGAllLinksManager.LIZIZ(strLIZLLL));
                    objectRef.element = StringBuilderCache.release(sb);
                }
                UGAllLinksManager.LJFF((String) objectRef.element, "page_enter_from", enterFrom);
                long jLIZ = UGAllLinksManager.LIZ(UGAllLinksManager.ID.DY_PENDANT);
                if (jLIZ > 0) {
                    uGAllLinksManager.injectMetrics((String) objectRef.element, "entry_start_timestamp", jLIZ);
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, (String) objectRef.element);
                smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0eqD
                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        UGAllLinksManager uGAllLinksManager2 = UGAllLinksManager.INSTANCE;
                        uGAllLinksManager2.injectMetrics(objectRef.element, "router_parse_duration", jCurrentTimeMillis2);
                        uGAllLinksManager2.injectMetrics(objectRef.element, "plugin_load_duration", jCurrentTimeMillis2);
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onSuccess();
                        }
                        if (Intrinsics.areEqual(enterFrom, "coin_pendant_view")) {
                            C1122690fDE.LIZIZ.LJ();
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj5) {
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onActionResult(obj5);
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onIntercept(String str2) {
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onIntercept(str2);
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMatched(String str2) {
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onMatched(str2);
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onMissed(String str2) {
                        UGAllLinksManager.INSTANCE.reportError(objectRef.element, "SmartRouter missed schema");
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onMissed(str2);
                        }
                    }

                    @Override // com.bytedance.router.OpenResultCallback
                    public final void onFail(String str2, String str3) {
                        String str4;
                        UGAllLinksManager uGAllLinksManager2 = UGAllLinksManager.INSTANCE;
                        String str5 = objectRef.element;
                        if (str3 == null) {
                            str4 = "";
                        } else {
                            str4 = str3;
                        }
                        uGAllLinksManager2.reportError(str5, str4);
                        OpenResultCallback openResultCallback2 = openResultCallback;
                        if (openResultCallback2 != null) {
                            openResultCallback2.onFail(str2, str3);
                        }
                    }
                });
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
                if (iCoinStrategyParamsServiceLIZ != null && (launchMode = iCoinStrategyParamsServiceLIZ.getLaunchMode()) != null) {
                    BaseBundle baseBundle = (BaseBundle) objectRef2.element;
                    ?? bundle = baseBundle;
                    if (baseBundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putString("launchMethod", launchMode);
                    objectRef2.element = bundle;
                }
                C1039703vE.LIZ.getClass();
                Object obj5 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                if (obj5 == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inject not found: ");
                    sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                }
                if (obj5 instanceof InterfaceC1102640egt) {
                    obj4 = obj5;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj4;
                String str2 = "";
                if (interfaceC1103330ei0 == null || (c1025390cgI = (C1025390cgI) interfaceC1103330ei0.getValue()) == null || (str = c1025390cgI.LIZ) == null) {
                    str = "";
                }
                if (map != null && (string = map.toString()) != null) {
                    str2 = string;
                }
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("app_page_info", str);
                c793650Uy0.LJFF("popup_business_type", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_fe_popup_show", c793650Uy0.LIZ, "com.ss.android.ugc.campaign.tech.TechEventHelper", "com.ss.android.ugc.campaign.tech.TechEventHelper", "fePopupShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                Bundle bundle2 = (Bundle) objectRef2.element;
                if (bundle2 != null) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putBundle("global_props", bundle2);
                    smartRouteBuildRoute.withParam(bundle3);
                }
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                if (campaignLogger2 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("open origin:");
                    sb3.append(schemaOrigin);
                    sb3.append(" actual:");
                    sb3.append((String) objectRef.element);
                    campaignLogger2.i("RouterImpl", StringBuilderCache.release(sb3));
                }
                smartRouteBuildRoute.open();
            }
        };
        Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class));
        if (obj4 != null && (obj4 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj4).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1039503vC.class), interfaceC1039503vC);
        InterfaceC1107860epJ interfaceC1107860epJ = new InterfaceC1107860epJ() { // from class: X.0ene
            @Override // X.InterfaceC1107860epJ
            public final long getServerTime() {
                return SpecActUtilImpl.LIZIZ().getServerTime();
            }
        };
        Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107860epJ.class));
        if (obj5 != null && (obj5 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj5).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1107860epJ.class), interfaceC1107860epJ);
        C803290VWi c803290VWi = new C803290VWi(fragmentActivity);
        Object obj6 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC780280UcR.class));
        if (obj6 != null && (obj6 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj6).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC780280UcR.class), c803290VWi);
    }

    public static void LIZJ(FragmentActivity fragmentActivity) {
        C803300VWj c803300VWj = new C803300VWj(fragmentActivity);
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj != null && (obj instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKK.class), c803300VWj);
        C1106820end c1106820end = new C1106820end(fragmentActivity);
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class));
        if (obj2 != null && (obj2 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj2).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1039403vB.class), c1106820end);
        C1106810enc c1106810enc = new C1106810enc(fragmentActivity);
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class));
        if (obj3 != null && (obj3 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj3).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC786540UmX.class), c1106810enc);
        C1107630eow c1107630eow = new C1107630eow();
        Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKL.class));
        if (obj4 != null && (obj4 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj4).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKL.class), c1107630eow);
    }

    public static void LIZIZ(FragmentActivity fragmentActivity) {
        C1102100eg1 c1102100eg1 = new C1102100eg1();
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKO.class));
        if (obj != null && (obj instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKO.class), c1102100eg1);
        C1102070efy c1102070efy = new C1102070efy();
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKP.class));
        if (obj2 != null && (obj2 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj2).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKP.class), c1102070efy);
        C806890VeG c806890VeG = new C806890VeG();
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKH.class));
        if (obj3 != null && (obj3 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj3).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKH.class), c806890VeG);
        C1107180eoD c1107180eoD = new C1107180eoD();
        Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKN.class));
        if (obj4 != null && (obj4 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj4).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKN.class), c1107180eoD);
        C1107400eoZ c1107400eoZ = new C1107400eoZ(fragmentActivity);
        Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKM.class));
        if (obj5 != null && (obj5 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj5).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKM.class), c1107400eoZ);
        C1106200emd c1106200emd = new C1106200emd(fragmentActivity);
        Object obj6 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKJ.class));
        if (obj6 != null && (obj6 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj6).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(C0UKJ.class), c1106200emd);
        C1106800enb c1106800enb = new C1106800enb(fragmentActivity);
        Object obj7 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106840enf.class));
        if (obj7 != null && (obj7 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj7).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1106840enf.class), c1106800enb);
        C1103310ehy c1103310ehy = new C1103310ehy();
        Object obj8 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class));
        if (obj8 != null && (obj8 instanceof InterfaceC1106010emK)) {
            ((InterfaceC1106010emK) obj8).LJIIIZ();
        }
        concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1102404Ct.class), c1103310ehy);
    }
}
