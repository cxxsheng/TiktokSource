package X;

import Y.AObjectS66S1200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdEcomSceneIdExperiment;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.commercialize.views.form.BottomFormDialogV2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.NationalTaskLink;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.feed.model.components.AwemeRawAdLynxComponentsKt;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.a;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.miniapp_distribute.service.IMiniAppDistributeService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1566370qkq {
    public static final String[] LIZ = {"webcast_room", "webcast_vs_draw", "webcast_vs_room"};
    public static final String[] LIZIZ = {"goods"};

    public static boolean LJIIIZ(int i) {
        return i == 25 || i == 45 || i == 38 || i == 2 || i == 81 || i == 4 || i == 35 || i == 5 || i == 6;
    }

    public static boolean LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (!TextUtils.equals("sslocal", lowerCase) && !TextUtils.equals("localsdk", lowerCase)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(String str) {
        if (str == null) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            for (String str2 : LIZ) {
                if (TextUtils.equals(str2, uri.getHost())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.ado", "matlivsch", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIL(C1552910qP8 c1552910qP8) {
        Context context = c1552910qP8.LIZ;
        if (context != null && c1552910qP8.LIZIZ != null && (context instanceof Activity) && IAdLandPageService.CC.get().canShowOnProfile(c1552910qP8.LIZIZ) && IAdLandPageService.CC.get().showAdPopUpWeb(c1552910qP8.LIZ())) {
            EventBusWrapper.post(new C959360axn());
            return true;
        }
        return false;
    }

    public static List<OfflineInfo.Phone> LJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return null;
        }
        OfflineInfo.Phone phone = new OfflineInfo.Phone();
        phone.setPhone(awemeRawAdLIZIZ.getPhoneNumber());
        phone.setEncryptKey(awemeRawAdLIZIZ.getPhoneKey());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(awemeRawAdLIZIZ.getInstancePhoneId());
        sb.append("");
        phone.setPhoneId(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getPhoneKey())) {
            phone.setSmart(1);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(phone);
        return arrayList;
    }

    public static boolean LJJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return false;
        }
        String lowerCase = uri.getScheme().toLowerCase(Locale.getDefault());
        if (TextUtils.isEmpty(lowerCase)) {
            return false;
        }
        if (LJIIJ(lowerCase)) {
            return true;
        }
        if (uri.getHost() != null) {
            String lowerCase2 = uri.getHost().toLowerCase(Locale.getDefault());
            if (TextUtils.equals(lowerCase2, "playlet") || TextUtils.equals(lowerCase2, "mix_video") || TextUtils.equals(lowerCase2, "poi")) {
                return true;
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        return ToolUtils.isInstalledApp(AppContextManager.INSTANCE.getApplicationContext(), intent);
    }

    public static String LJII(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isUseGoodsDetail()) {
            return LJIIIIZZ(str, awemeRawAdLIZIZ.getCreativeIdStr(), awemeRawAdLIZIZ.getLogExtra());
        }
        return str;
    }

    public static boolean LJIJ(Context context, String str) {
        if ((context instanceof Activity) && IAdLandPageService.CC.get().showAdLightWebPageView((Activity) context, str, null)) {
            EventBusWrapper.post(new C959360axn());
            return true;
        }
        return false;
    }

    public static void LJJIIZ(JSONObject jSONObject, String str) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, 0.75f);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "safinpflj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJJIIZI(String str, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, 0);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "safinpint3j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static boolean LJJIJIIJIL(Context context, Intent intent) {
        if (context != null && intent != null) {
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                C1558390qXy.LIZ(context, intent);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "stac", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static String LJIIL(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject(str2);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "mergeEcParams", "org/json/JSONException", ProfileManager.VERSION);
            return str2;
        }
    }

    public static void LJIILIIL(Context context, Aweme aweme) {
        if (context != null && aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            String phoneNumber = AwemeRawAdExtensions.LIZIZ(aweme).getPhoneNumber();
            if (TextUtils.isEmpty(phoneNumber)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tel:");
            sb.append(phoneNumber);
            Intent intent = new Intent("android.intent.action.DIAL", Uri.parse(StringBuilderCache.release(sb)));
            intent.setFlags(268435456);
            LJJIJIIJIL(context, intent);
        }
    }

    public static Uri LJJIIJ(Uri uri, String str) {
        if (uri == null) {
            return null;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null || !queryParameterNames.contains(str)) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str2 : queryParameterNames) {
            if (!str2.equals(str)) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        return builderClearQuery.build();
    }

    public static void LIZ(AwemeRawAd awemeRawAd, String str) {
        if (awemeRawAd != null && !TextUtils.isEmpty(awemeRawAd.getLiveProductId()) && !TextUtils.isEmpty(str)) {
            String strLJ = LJ(awemeRawAd.getLiveProductId(), "search_live_card");
            if (TextUtils.isEmpty(strLJ)) {
                return;
            }
            if (SearchAdEcomSceneIdExperiment.LIZ()) {
                try {
                    String queryParameter = Uri.parse(str).getQueryParameter("ecom_live_params");
                    if (queryParameter != null) {
                        strLJ = LJIIL(queryParameter, strLJ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "appendEcParamsForLiveProduct", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            awemeRawAd.setOpenUrl(Uri.parse(str).buildUpon().appendQueryParameter("ecom_live_params", strLJ).appendQueryParameter("pop_type", "ecom_list_panel").appendQueryParameter("need_manual_clear_ec_params", ProfileManager.VERSION).build().toString());
        }
    }

    public static String LJ(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("product_id", str);
            jSONObject.put("pop_goods_detail", 1);
            jSONObject.put("should_not_show_panel", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ecom_group_type", "live");
            jSONObject2.put("ecom_entrance_form", str2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("outer_and_entrance_info_params", jSONObject2);
            jSONObject.put("tracker_params", jSONObject3);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "geeclivp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LJJIII(Aweme aweme, String str) {
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            String openUrl = AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl();
            if (LJIIJJI(openUrl) && !TextUtils.isEmpty(openUrl)) {
                try {
                    AwemeRawAdExtensions.LIZIZ(aweme).setOpenUrl(LJJIIJZLJL(Uri.parse(openUrl), "event_type", str).toString());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "prlivadopurifnee", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public static void LJJIJIIJI(Context context, String str) {
        Integer intOrNull;
        if (context != null && str != null) {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent();
            intent.setData(Uri.parse(uri.getQueryParameter("url")));
            String queryParameter = uri.getQueryParameter("immersive_mode");
            String queryParameter2 = uri.getQueryParameter("enter_from");
            String queryParameter3 = uri.getQueryParameter("author_id");
            if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null && intOrNull.intValue() == 1) {
                intent.putExtra("use_ordinary_web", false);
            }
            if (queryParameter2 != null) {
                intent.putExtra("quick_shop_enter_from", queryParameter2);
            }
            if (queryParameter3 != null) {
                intent.putExtra("owner_id", queryParameter3);
            }
            intent.putExtra("web_type", 2);
            AppBaseUtils.LIZJ(context, intent);
        }
    }

    public static String LIZLLL(String str, boolean z) throws JSONException {
        String str2;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            JSONObject jSONObject2 = new JSONObject();
            LJJIIZ(jSONObject2, "rate");
            LJJIIZI("dimming", jSONObject2);
            LJJIIZI("second_full_screen", jSONObject2);
            LJJIIZI("top_nav_bar", jSONObject2);
            if (!TextUtils.isEmpty("xscreen_config")) {
                try {
                    jSONObject.put("xscreen_config", jSONObject2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "safinpobj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LJJIIZ(jSONObject, "normal_height_split_rate");
        }
        if (!TextUtils.isEmpty("full_screen_scrol_dismiss")) {
            try {
                jSONObject.put("full_screen_scrol_dismiss", true);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.ado", "safinpboo6j", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Uri uri = Uri.parse(str2);
        builder.scene("025001");
        builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
        builder.bdpLogLaunchFrom("ad");
        builder.customField("launch_config", jSONObject);
        if (!"microgame".equals(uri.getHost())) {
            builder.bdpLogLocation("ad_40001_2");
        }
        SchemaInfo schemaInfoBuild = builder.build();
        IMiniAppDistributeService iMiniAppDistributeServiceLJ = MiniAppDistributeService.LJ();
        if (iMiniAppDistributeServiceLJ.LIZJ() && BdpApiUtils.isMicroAppSchema(str)) {
            a aVarLIZIZ = iMiniAppDistributeServiceLJ.LIZIZ(new C19868312hi("025001", "ad_40001_2", "ad", "ad_special", "ad_special", "ad_40001_2", DistributeType.NATIVE));
            aVarLIZIZ.LIZ = schemaInfoBuild.toSchema();
            aVarLIZIZ.LIZIZ = new ExtraParams();
            return aVarLIZIZ.LIZLLL();
        }
        if (schemaInfoBuild == null) {
            return "";
        }
        return schemaInfoBuild.toSchema();
    }

    public static boolean LJIIZILJ(Context context, Aweme aweme, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || TextUtils.isEmpty(awemeRawAdLIZIZ.getLightWebUrl()))) {
            return false;
        }
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        return LJIJ(context, C1549140qJ3.LIZIZ(i));
    }

    public static boolean LJIJJLI(Context context, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return MiniAppServiceProxy.inst().getService().openMiniApp(context, LIZLLL(str, z), new ExtraParams());
    }

    public static JSONObject LJFF(String str, String str2, String str3) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str);
            }
            jSONObject.put("creative_id", str2);
            jSONObject.put("log_extra", str3);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "gdel6expar2", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static String LJIIIIZZ(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (!str.contains("://ec_goods_detail") && !str.contains("://goods/store")) {
                return str;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("creative_id", str2).appendQueryParameter("log_extra", str3).build().toString();
        }
        return str;
    }

    public static void LIZIZ(AwemeRawAd awemeRawAd, String str, String str2) {
        if (!TextUtils.isEmpty(awemeRawAd.getVideoProductId()) && !TextUtils.isEmpty(str)) {
            String strLJ = LJ(awemeRawAd.getVideoProductId(), str2);
            if (TextUtils.isEmpty(strLJ)) {
                return;
            }
            awemeRawAd.setOpenUrl(Uri.parse(str).buildUpon().appendQueryParameter("ecom_live_params", strLJ).appendQueryParameter("pop_type", "ecom_list_panel").appendQueryParameter("need_manual_clear_ec_params", ProfileManager.VERSION).build().toString());
        }
    }

    public static void LIZJ(Context context, Aweme aweme, int i) {
        if (!aweme.isAd()) {
            return;
        }
        if (CommonAdDataBaseUtils.LJJJJLL(aweme)) {
            EnterpriseServiceImpl.LJJJJLL().LJJJJI((Activity) context, LJI(aweme), AnonymousClass1980.LJIIJ(i), null);
            return;
        }
        if (!TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(aweme).getPhoneKey()) && (context instanceof Activity)) {
            String strLJIIJ = AnonymousClass1980.LJIIJ(i);
            String str = SmartPhoneSDKHelper.LIZ;
            AnonymousClass1199.LIZ.getClass();
            SmartPhoneSDKHelper.LIZ((Activity) context, aweme, strLJIIJ);
            return;
        }
        LJIILIIL(context, aweme);
    }

    public static void LJIJJ(Context context, NationalTaskLink nationalTaskLink, boolean z) {
        if (context != null && nationalTaskLink != null) {
            String openUrl = nationalTaskLink.getOpenUrl();
            if (!TextUtils.isEmpty(nationalTaskLink.getOpenUrl()) && BdpApiUtils.isAppBrandSchema(openUrl)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(openUrl);
                sb.append("&schema_from=ad_link");
                String strRelease = StringBuilderCache.release(sb);
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("&position=comment_page");
                    openUrl = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("&position=in_video_tag");
                    openUrl = StringBuilderCache.release(sb3);
                }
            }
            if (!LJIILLIIL(context, openUrl, false, null)) {
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = context;
                c1554290qRM.LJIIIZ = nationalTaskLink.getWebUrl();
                iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
            }
        }
    }

    public static void LJJI(Context context, StarAtlasLink starAtlasLink, boolean z) {
        if (context != null && starAtlasLink != null) {
            String openUrl = starAtlasLink.getOpenUrl();
            if (!TextUtils.isEmpty(starAtlasLink.getOpenUrl()) && BdpApiUtils.isAppBrandSchema(openUrl)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(openUrl);
                sb.append("&schema_from=ad_link");
                String strRelease = StringBuilderCache.release(sb);
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("&position=comment_page");
                    openUrl = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("&position=in_video_tag");
                    openUrl = StringBuilderCache.release(sb3);
                }
            }
            if (!LJIILLIIL(context, openUrl, false, null)) {
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = context;
                c1554290qRM.LJIIIZ = starAtlasLink.getWebUrl();
                iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
            }
        }
    }

    public static Uri LJJIIJZLJL(Uri uri, String str, String str2) {
        if (!TextUtils.isEmpty(str) && uri != null && !TextUtils.isEmpty(uri.toString())) {
            if (uri.getQueryParameter(str) == null) {
                return uri.buildUpon().appendQueryParameter(str, str2).build();
            }
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            for (String str3 : uri.getQueryParameterNames()) {
                if (!TextUtils.equals(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }

    public static boolean LJJIJ(String str, Aweme aweme, int i) {
        boolean z;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (AwemeRawAdLynxComponentsKt.LIZ(awemeRawAdLIZIZ) != null || (awemeRawAdLIZIZ.getPkgInfos() != null && awemeRawAdLIZIZ.getPkgInfos().getJumpWeb()))) {
            z = true;
        } else {
            z = false;
        }
        if (i != 1 && i != 18 && i != 41 && i != 61) {
            if (i != 38 && i != 51 && i != 53 && i != 49 && i != 52 && i != 50 && i != 57) {
                if (i != 4 && i != 81 && i != 35 && i != 5 && i != 36 && i != 71 && i != 72) {
                    if (i == 6) {
                        if (!z) {
                            return false;
                        }
                    } else if (i != 11 && i != 14 && i != 12 && i != 13 && i != 15 && i != 20 && i != 19 && i != 21 && i != 60 && i != 7 && i != 37) {
                        if (i == 8) {
                            if (z) {
                                return true;
                            }
                        } else if (i != 34 && i != 22 && i != 23) {
                            if (i == 24) {
                                if (z) {
                                    return true;
                                }
                            } else if (i == 27 || i == 30 || i == 28 || i == 29 || i == 31) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
                return true;
            }
            if (TextUtils.equals("counsel", str) && i == 38) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[Catch: Exception -> 0x00cb, TryCatch #3 {Exception -> 0x00cb, blocks: (B:26:0x0060, B:28:0x006a, B:29:0x0076, B:33:0x0086), top: B:98:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086 A[Catch: Exception -> 0x00cb, TRY_LEAVE, TryCatch #3 {Exception -> 0x00cb, blocks: (B:26:0x0060, B:28:0x006a, B:29:0x0076, B:33:0x0086), top: B:98:0x0060 }] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJI(android.content.Context r29, com.ss.android.ugc.aweme.commercialize.model.LinkData r30, com.ss.android.ugc.aweme.feed.model.Aweme r31) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1566370qkq.LJIJI(android.content.Context, com.ss.android.ugc.aweme.commercialize.model.LinkData, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static boolean LJIILLIIL(Context context, String str, boolean z, C1550150qKg c1550150qKg) {
        return LJIILL(context, str, null, null, z, c1550150qKg);
    }

    public static boolean LJIILJJIL(Context context, Aweme aweme, String str, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (context == null || aweme == null || !aweme.isAd() || TextUtils.isEmpty(str) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        Intent intent = new Intent(context, (Class<?>) BottomFormDialogV2.class);
        intent.putExtra("url", str);
        intent.putExtra("ad_id", awemeRawAdLIZIZ.getCreativeId());
        intent.putExtra("ad_type", awemeRawAdLIZIZ.getType());
        intent.putExtra("ad_system_origin", awemeRawAdLIZIZ.getSystemOrigin());
        intent.putExtra("ad_id", awemeRawAdLIZIZ.getCreativeId());
        intent.putExtra("bundle_download_app_log_extra", awemeRawAdLIZIZ.getLogExtra());
        intent.putExtra("aweme_id", aweme.getAid());
        intent.putExtra("click_from", i);
        return LJJIJIIJIL(context, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJJIFFI(final int i, final Activity activity, final Aweme aweme, String str) {
        IAdLandPageService iAdLandPageService = IAdLandPageService.CC.get();
        C1556130qUK c1556130qUK = new C1556130qUK();
        c1556130qUK.LIZ(new AObjectS66S1200000_31(activity, aweme, str, 1));
        iAdLandPageService.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ).setAdLightWebPageViewCallback(new InterfaceC1556170qUO() { // from class: X.0qpk
            @Override // X.InterfaceC1556170qUO
            public final void LIZ() {
            }

            @Override // X.InterfaceC1556170qUO
            public final void onHide() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AdOpenBaseUtils$2_onHide");
                final Activity activity2 = activity;
                final int i2 = R.id._0e_res_0x7f0a0475;
                transmitHandler.post(new Runnable() { // from class: X.0qV6
                    @Override // java.lang.Runnable
                    public final void run() {
                        IAdLandPageService.CC.get().releaseAdLightWebPage(activity2, Integer.valueOf(i2));
                    }
                });
            }

            @Override // X.InterfaceC1556170qUO
            public final void onShow() {
                if (i == 46) {
                    HashMap map = new HashMap();
                    map.put("enter_method", "feeds");
                    map.put("enter_from", "");
                    if (C19IA.LIZ) {
                        PlayableServiceImpl.LJIIIIZZ().LIZIZ("ads_explain_click");
                    }
                    InteractivePlayableServiceImpl.LJI().LIZJ(aweme, "ads_explain_click");
                    TrackerAttributionWrapper.LIZJ("ads_explain_click", "com.ss.android.ugc.aweme.commercialize.utils.AdOpenBaseUtils", "com.ss.android.ugc.aweme.commercialize.utils.AdOpenBaseUtils$2", "onShow", "()V", "0", map);
                }
            }
        });
        IAdLandPageService iAdLandPageService2 = IAdLandPageService.CC.get();
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        if (iAdLandPageService2.showAdLightWebPageView(activity, C1549140qJ3.LIZIZ(i), Integer.valueOf(R.id._0e_res_0x7f0a0475))) {
            EventBusWrapper.post(new C959360axn());
            return true;
        }
        return false;
    }

    public static boolean LJJ(Context context, Aweme aweme, boolean z, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isUseGoodsDetail()) {
            return false;
        }
        if (z) {
            openUrl = awemeRawAdLIZIZ.getProductDetailUrl();
        } else {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        }
        if (TextUtils.isEmpty(openUrl)) {
            return false;
        }
        if (!openUrl.contains("fullscreen")) {
            try {
                openUrl = Uri.parse(openUrl).buildUpon().appendQueryParameter("fullscreen", "0").build().toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "opqiasixopur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            openUrl = Uri.parse(openUrl).buildUpon().appendQueryParameter("is_from_ad", ProfileManager.VERSION).appendQueryParameter("enable_common_ad_track", ProfileManager.VERSION).build().toString();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.ado", "opqiasixopur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (openUrl.contains("://goods/store")) {
            try {
                openUrl = Uri.parse(openUrl).buildUpon().appendQueryParameter("modal", "seven_split").appendQueryParameter("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("is_from_ad", ProfileManager.VERSION).put("enable_common_ad_track", ProfileManager.VERSION).put("creative_id", awemeRawAdLIZIZ.getCreativeId()))).build().toString();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com1.ut.ado", "opqiasixopur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        return C215288197b.LIZIZ.startAdsAppActivity(context, C1566360qkp.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme), LJII(aweme, openUrl), str));
    }

    public static boolean LJIILL(Context context, String str, String str2, KitType kitType, boolean z, C1550150qKg c1550150qKg) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJIJ(str);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        C1554600qRr c1554600qRr = c1554520qRj.LIZJ;
        c1554600qRr.LJIIIIZZ = c1550150qKg;
        C1554530qRk c1554530qRk = c1554520qRj.LIZLLL;
        c1554530qRk.LIZLLL = str2;
        c1554530qRk.LJ = kitType;
        c1554600qRr.LIZJ = z;
        return AdRouterTaskFactoryServiceImpl.LJIILIIL().LJII(c1554520qRj, context).execute();
    }
}
