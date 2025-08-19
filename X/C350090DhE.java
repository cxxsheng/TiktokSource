package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.sku.common.controller.SkuCommonBigPicCacheController;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350090DhE {
    public final IOrderSchema LIZ;
    public final C350170DhM LIZIZ;
    public InterfaceC349950Dh0 LIZJ;
    public Map<String, String> LIZLLL;

    public final String LIZJ() {
        if (BuyNowPerformanceOpt.LJII()) {
            return this.LIZ.getMegaObjectInStringWithFilter(SetsKt__SetsKt.setOf((Object[]) new String[]{"log_data", "entrance_info"}));
        }
        return this.LIZ.getMegaObjectJsonString();
    }

    public final JSONObject LIZIZ() throws JSONException {
        String str;
        if (this.LIZ.LIZIZ()) {
            str = "ultimateBuyNow";
        } else {
            str = "buyNow";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biometric_params", ProfileManager.VERSION);
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        jSONObject.put("is_jailbreak", companion.getInstance().getJailBreak());
        jSONObject.put("cj_sdk", companion.getInstance().getSDKVersion());
        jSONObject.put("bio_type", companion.getInstance().getBioType());
        jSONObject.put("installed_union_pay_app", C347850Ddc.LJ());
        jSONObject.put("finance_risk", C347850Ddc.LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("buy_now_page_type", str), TuplesKt.to("eztf_source_page", C337620D5h.LJIIIZ(this.LIZ.getQueryParam("eztf_sdk_extra"))))));
        return jSONObject;
    }

    public final String LJ() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Integer intOrNull;
        Object objCreateFailure;
        String str;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        Context applicationContext = eCAppInfoService.getApplicationContext();
        JSONObject jSONObjectLIZ = this.LIZ.LIZ();
        Integer intOrNull2 = null;
        if (jSONObjectLIZ != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        SlcDisplayMetrics slcDisplayMetricsLIZ = new C350060DhB(!this.LIZ.LIZIZ(), !this.LIZ.LIZIZ()).LIZ();
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "user_id", ECUserService.INSTANCE.getCurrentUserId());
        KtSafeMethodExtensionKt.safePut(jSONObject, "device_id", eCAppInfoService.getServerDeviceId());
        KtSafeMethodExtensionKt.safePut(jSONObject, Constants.APP_ID, eCAppInfoService.getAppId());
        KtSafeMethodExtensionKt.safePut(jSONObject, Constants.EXTRA_KEY_APP_VERSION, eCAppInfoService.getAppVersionName());
        String appVersion = eCAppInfoService.getAppVersion();
        if (appVersion != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion);
        } else {
            intOrNull = null;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "version_code", intOrNull);
        KtSafeMethodExtensionKt.safePut(jSONObject, "os", "android");
        KtSafeMethodExtensionKt.safePut(jSONObject, "page_type", "yata_android");
        if (applicationContext != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "hide_pwd_confirm", Boolean.valueOf(C337620D5h.LJIIJJI(C362870E4k.LIZ(applicationContext, "HIDE_NO_PWD_CONFIRM"), false)));
        }
        JSONObject jSONObject2 = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject2, "bottom_offset", 0);
        jSONObject2.put("system_navigation_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat(Integer.valueOf(ScreenUtils.getNavigationBarBackgroundHeight(applicationContext)), slcDisplayMetricsLIZ)));
        jSONObject2.put("iesec_buy_now_opt_footer_margin", ECSettingKeys.getIESEC_BUY_NOW_OPT_FOOTER_MARGIN());
        try {
            objCreateFailure = Integer.valueOf(StatusBarUtils.getStatusBarHeight(applicationContext));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.sta17.buy9", "geexi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = 0;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject2, "status_bar_height", Float.valueOf(SlcDimensExtensionsKt.slcPxToDpFloat((Number) objCreateFailure, slcDisplayMetricsLIZ)));
        KtSafeMethodExtensionKt.safePut(jSONObject, "client_params", jSONObject2);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject, "entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        C350170DhM c350170DhM = this.LIZIZ;
        if (c350170DhM != null) {
            str = c350170DhM.LIZ;
        } else {
            str = null;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "buynow_session_id", str);
        ECAppInfoService eCAppInfoService2 = ECAppInfoService.INSTANCE;
        KtSafeMethodExtensionKt.safePut(jSONObject, "is_accessible", Boolean.valueOf(C352630DlK.LIZIZ(eCAppInfoService2.getApplicationContext())));
        KtSafeMethodExtensionKt.safePut(jSONObject, "systemFontScale", eCAppInfoService2.getCurrentFontScale());
        JSONObject jSONObject3 = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject3, "page_type", "YATA_Android");
        String appVersion2 = eCAppInfoService2.getAppVersion();
        if (appVersion2 != null) {
            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(appVersion2);
        }
        KtSafeMethodExtensionKt.safePut(jSONObject3, "version_code", intOrNull2);
        KtSafeMethodExtensionKt.safePut(jSONObject3, Constants.APP_ID, eCAppInfoService2.getAppId());
        KtSafeMethodExtensionKt.safePut(jSONObject3, "yata_version", "1.21.0");
        KtSafeMethodExtensionKt.safePut(jSONObject3, "slice_version", "2.24");
        KtSafeMethodExtensionKt.safePut(jSONObject, "client_version", jSONObject3);
        Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
        int iLIZ = SkuBuyNowPanelHeightHelper.LIZ(Integer.valueOf(C337620D5h.LJIILJJIL(this.LIZ.getQueryParam("height_percent"), 0)), this.LIZ.getQueryParam("scene_type"));
        this.LIZ.replaceOrAppendParam("height_percent", String.valueOf(iLIZ));
        KtSafeMethodExtensionKt.safePut(jSONObject, "height_percent", Integer.valueOf(iLIZ));
        KtSafeMethodExtensionKt.safePut(jSONObject, "sub_height_percent", Integer.valueOf(SkuBuyNowPanelHeightHelper.LIZIZ().getSubHeightPercent()));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    public final Map<String, String> LIZLLL(boolean z) {
        Map<String, String> allQueryParams;
        Map<String, String> linkedHashMap;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        WeakReference<Object> weakReference;
        Object obj = null;
        if (BuyNowPerformanceOpt.LJII()) {
            Map<String, String> allQueryParams2 = this.LIZ.getAllQueryParams();
            if (allQueryParams2 != null && (allQueryParams = MapsKt__MapsKt.toMutableMap(allQueryParams2)) != null) {
                allQueryParams.remove("mega_object");
                allQueryParams.remove("buynow_time");
                allQueryParams.remove("log_data");
                allQueryParams.remove("entrance_info");
                if (BuyNowPerformanceOpt.LIZ()) {
                    allQueryParams.put("show_detail_entrance", String.valueOf(C337620D5h.LIZJ(allQueryParams.get("detail_url"))));
                    allQueryParams.remove("detail_url");
                }
            } else {
                allQueryParams = null;
            }
        } else {
            allQueryParams = this.LIZ.getAllQueryParams();
        }
        if (!TypeIntrinsics.isMutableMap(allQueryParams) || (linkedHashMap = allQueryParams) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (z) {
            linkedHashMap = C0D1I.LIZIZ(linkedHashMap);
        }
        if (!Intrinsics.areEqual(linkedHashMap, allQueryParams) && allQueryParams != null) {
            linkedHashMap.putAll(allQueryParams);
        }
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            C350170DhM c350170DhM = this.LIZIZ;
            if (c350170DhM != null && (weakReference = c350170DhM.LIZJ) != null) {
                obj = weakReference.get();
            }
            AddressResult address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, "a1.b7411.c0.d0", 0, 4, null);
            if (address$default != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                linkedHashMap.put("ec_address_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        return linkedHashMap;
    }

    public final C350230DhS LIZ(boolean z) {
        C363220E5t c363220E5t;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        C363220E5t c363220E5t2;
        boolean zAreEqual = Intrinsics.areEqual(this.LIZ.getQueryParam("enter_from_live_saas"), ProfileManager.VERSION);
        int iLIZ = C2347921Gol.LIZ();
        int iLIZIZ = C2347921Gol.LIZIZ(zAreEqual);
        int iLIZ2 = C350670DiA.LIZ(this.LIZ);
        Map<String, Object> mapLIZ = null;
        if (this.LIZ.LIZIZ()) {
            String queryParam = this.LIZ.getQueryParam("spec_mode");
            int i = 1;
            if (queryParam == null || queryParam.length() == 0) {
                String queryParam2 = this.LIZ.getQueryParam("id");
                if (queryParam2 == null) {
                    queryParam2 = "";
                }
                C348940DfN c348940DfNLIZ = SkuCommonBigPicCacheController.LIZ(queryParam2);
                if (c348940DfNLIZ != null) {
                    if (!c348940DfNLIZ.LIZ) {
                        i = 2;
                    }
                    long j = c348940DfNLIZ.LIZIZ / 1000;
                    this.LIZ.replaceOrAppendParam("spec_mode", String.valueOf(i));
                    this.LIZ.replaceOrAppendParam("spec_mode_time", String.valueOf(j));
                }
            }
            this.LIZ.replaceOrAppendParam("panel_width", String.valueOf(C350050DhA.LIZIZ()));
            this.LIZ.replaceOrAppendParam("panel_height", String.valueOf(C350050DhA.LIZ()));
            this.LIZLLL = LIZLLL(z);
            C350100DhF c350100DhF = new C350100DhF(LJ(), C337620D5h.LJIJJ(this.LIZLLL), LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
            String queryParam3 = this.LIZ.getQueryParam("ultimate_buy_ab");
            if (queryParam3 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam3);
            } else {
                intOrNull = null;
            }
            String queryParam4 = this.LIZ.getQueryParam("ultimate_buy_version");
            if (queryParam4 != null) {
                intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam4);
            } else {
                intOrNull2 = null;
            }
            String queryParam5 = this.LIZ.getQueryParam("is_single_sku");
            if (queryParam5 != null) {
                intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParam5);
            } else {
                intOrNull3 = null;
            }
            C350170DhM c350170DhM = this.LIZIZ;
            if (c350170DhM != null && (c363220E5t2 = c350170DhM.LIZIZ) != null) {
                mapLIZ = c363220E5t2.LIZ();
            }
            C350120DhH c350120DhH = new C350120DhH(c350100DhF, null, null, intOrNull, intOrNull2, intOrNull3, "1.21.0", mapLIZ);
            this.LIZJ = c350120DhH;
            Intrinsics.checkNotNull(c350120DhH, "null cannot be cast to non-null type com.bytedance.android.shopping.buynow.data.remote.UltimateBuyRequest");
            return new C350230DhS(c350120DhH, iLIZ, iLIZIZ, Integer.valueOf(iLIZ2));
        }
        this.LIZLLL = LIZLLL(z);
        C350100DhF c350100DhF2 = new C350100DhF(LJ(), C337620D5h.LJIJJ(LIZLLL(z)), LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
        C350170DhM c350170DhM2 = this.LIZIZ;
        if (c350170DhM2 != null && (c363220E5t = c350170DhM2.LIZIZ) != null) {
            mapLIZ = c363220E5t.LIZ();
        }
        C350130DhI c350130DhI = new C350130DhI(c350100DhF2, "1.21.0", mapLIZ);
        this.LIZJ = c350130DhI;
        Intrinsics.checkNotNull(c350130DhI, "null cannot be cast to non-null type com.bytedance.android.shopping.buynow.data.remote.BuyNowRequest");
        return new C350230DhS(c350130DhI, iLIZ, iLIZIZ, Integer.valueOf(iLIZ2));
    }

    public C350090DhE(IOrderSchema orderSchema, C350170DhM c350170DhM) {
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        this.LIZ = orderSchema;
        this.LIZIZ = c350170DhM;
    }
}
