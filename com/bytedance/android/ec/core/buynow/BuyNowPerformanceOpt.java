package com.bytedance.android.ec.core.buynow;

import O.O;
import X.C351350DjG;
import X.C351360DjH;
import X.C351370DjI;
import X.C351380DjJ;
import X.C599240NVn;
import android.content.Context;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowPerformanceOpt {
    public static Boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt$performanceAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
            IECABHostService iECHostABService;
            Boolean bool = BuyNowPerformanceOpt.LIZ;
            if (BuyNowPerformanceOpt.LIZ == null) {
                BuyNowPerformanceOpt.LIZ = Boolean.FALSE;
            }
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null && (iECHostABService = iEShoppingHostService.getIECHostABService()) != null) {
                return iECHostABService.getEnumerateValues(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"buy_now_slice_template_config_opt", "ab_buy_now_precreate_slice_view", "buy_now_render_simplify", "buynow_firstscreen_container_opt", "buynow_enable_close_sku_opt", "buy_now_preconnect_url", "buy_now_entrance_simplify", "ultimate_buynow_enable_style_merge_opt", "iesec_enable_yata_ultimate_buy_response_cache", "iesec_enable_yata_sku_params_simplify", "iesec_enable_pass_through_deprecated", "iesec_live_enable_pass_through_deprecated", "iesec_enable_cache_recommend_info", "iesec_enable_cache_detail_url"}));
            }
            return null;
        }
    });

    public static Map LJFF() {
        return (Map) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("iesec_enable_cache_detail_url"), (Object) 1);
        }
        return false;
    }

    public static boolean LIZIZ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("iesec_enable_cache_recommend_info"), (Object) 1);
        }
        return false;
    }

    public static boolean LIZJ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("iesec_enable_pass_through_deprecated"), (Object) 1);
        }
        return false;
    }

    public static boolean LIZLLL() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("buy_now_entrance_simplify"), (Object) 2);
        }
        return false;
    }

    public static boolean LJ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("buy_now_entrance_simplify"), (Object) 1);
        }
        return false;
    }

    public static boolean LJI() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("ab_buy_now_precreate_slice_view"), (Object) 1);
        }
        return false;
    }

    public static boolean LJII() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("buy_now_render_simplify"), (Object) 1);
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("iesec_enable_yata_sku_params_simplify"), (Object) 1);
        }
        return false;
    }

    public static boolean LJIIIZ() {
        Map mapLJFF = LJFF();
        if (mapLJFF != null) {
            return Intrinsics.areEqual(mapLJFF.get("buy_now_slice_template_config_opt"), (Object) 1);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    public static void LJIIJ(BuyNowBizCode buynowBizCode) {
        C351370DjI c351370DjI;
        SlcGeckoChannelPreloadInfo slcGeckoChannelPreloadInfo;
        Map<String, List<C351380DjJ>> mapLIZJ;
        List list;
        List<C351380DjJ> list2;
        Map<String, List<Map<String, Object>>> map;
        ?? EmptyList;
        List<SlcTemplatePreloadInfo> list3;
        Intrinsics.checkNotNullParameter(buynowBizCode, "buynowBizCode");
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        String value = buynowBizCode.getValue();
        BuyNowBizCode buyNowBizCode = BuyNowBizCode.YATA_SKUBUY;
        if (Intrinsics.areEqual(value, buyNowBizCode.getValue()) && LJIIIZ()) {
            c351370DjI = new C351370DjI("performance_opt_ultimate_buynow", "ultimate_buynow");
        } else if (Intrinsics.areEqual(buynowBizCode.getValue(), buyNowBizCode.getValue()) && !LJIIIZ()) {
            c351370DjI = new C351370DjI("ultimate_buynow", "ultimate_buynow");
        } else if (Intrinsics.areEqual(buynowBizCode.getValue(), BuyNowBizCode.CONTINUE_PAY.getValue())) {
            c351370DjI = new C351370DjI("continue_pay", "continue_pay");
        } else if (LJIIIZ()) {
            c351370DjI = new C351370DjI("performance_opt_single_product", "single_normal_product");
        } else {
            c351370DjI = new C351370DjI("single_normal_product", "single_normal_product");
        }
        C351360DjH buy_now_slice_template_preload = ECSettingKeys.getBUY_NOW_SLICE_TEMPLATE_PRELOAD();
        Map<String, List<Map<String, Object>>> map2 = null;
        if (buy_now_slice_template_preload.LIZIZ()) {
            Map<String, List<C351380DjJ>> mapLIZJ2 = buy_now_slice_template_preload.LIZJ();
            if ((mapLIZJ2 != null && (list2 = mapLIZJ2.get(c351370DjI.LIZ)) != null) || ((mapLIZJ = buy_now_slice_template_preload.LIZJ()) != null && (list2 = mapLIZJ.get(c351370DjI.LIZIZ)) != null)) {
                ArrayList arrayList = new ArrayList();
                for (C351380DjJ c351380DjJ : list2) {
                    int iLIZIZ = c351380DjJ.LIZIZ();
                    Map<String, List<SlcTemplatePreloadInfo>> mapLIZ = buy_now_slice_template_preload.LIZ();
                    if (mapLIZ != null && (list3 = mapLIZ.get(c351380DjJ.LIZ())) != null) {
                        EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                        for (SlcTemplatePreloadInfo slcTemplatePreloadInfo : list3) {
                            EmptyList.add(new SlcTemplatePreloadInfo(slcTemplatePreloadInfo.getName(), slcTemplatePreloadInfo.getUrl(), slcTemplatePreloadInfo.getNum() * iLIZIZ));
                        }
                    } else {
                        EmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, (Iterable) EmptyList);
                }
                list = CollectionsKt___CollectionsKt.toList(arrayList);
            } else {
                list = null;
            }
            String buy_now_slice_fields_preload = ECSettingKeys.getBUY_NOW_SLICE_FIELDS_PRELOAD();
            if (buy_now_slice_fields_preload != null) {
                try {
                    new StringBuilder();
                    Map<String, List<Map<String, Object>>> mapLIZ2 = ((C351350DjG) GsonHelper.get().fromJson(O.C("{\"map\":", buy_now_slice_fields_preload, "}"), C351350DjG.class)).LIZ();
                    Result.m1866constructorimpl(mapLIZ2);
                    map = mapLIZ2;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.buy.buy12", "pretem", "java/lang/Throwable", ProfileManager.VERSION);
                    ?? CreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(CreateFailure);
                    map = CreateFailure;
                }
                if (!Result.m1872isFailureimpl(map)) {
                    map2 = map;
                }
                map2 = map2;
            }
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(list, map2, LJI());
        } else {
            slcGeckoChannelPreloadInfo = new SlcGeckoChannelPreloadInfo(null, null, false);
        }
        SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, buynowBizCode.getValue(), "ecom_buynow_card_template", C599240NVn.LIZIZ(applicationContext), new ALambdaS838S0100000_7(slcGeckoChannelPreloadInfo, 41), null, 16, null);
    }
}
