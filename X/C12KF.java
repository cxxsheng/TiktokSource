package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.depend.IRouterDepend;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12KF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KF {
    public static final String LIZ = C12KF.class.getSimpleName();
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId());
        sb.append("://mini_app");
        LIZIZ = StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "lynx_landing_page";
        }
        return str.contains("landing_page");
    }

    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.endsWith(".apk") && !str.startsWith("https://ad.toutiao.com/advertiser_package/dl")) {
            return false;
        }
        return true;
    }

    public static AdDownloadEventConfig LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "lynx_landing_page";
        }
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setClickOpenLabel("click_open_detail");
        builder.setStorageDenyLabel("storage_deny_detail");
        builder.setDownloadScene(1);
        builder.setIsEnableClickEvent(false);
        builder.setIsEnableNoChargeClickEvent(true);
        builder.setIsEnableV3Event(false);
        return builder.build();
    }

    public static boolean LJI(Context context, String str, JSONObject jSONObject, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str3)) {
                str3 = "lynx_landing_page";
            }
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.enterFrom("ads");
            builder.scene(MicroConstants.Scene.AD_LINK);
            builder.position("ads");
            builder.setAdParams(str2);
            builder.setEventTag(str3);
            builder.setExtra(jSONObject);
            return MiniAppServiceProxy.inst().getService().openMiniApp(context, str, builder.build());
        }
        return false;
    }

    public static void LIZLLL(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        String str4 = str;
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = "lynx_landing_page";
        }
        try {
            jSONObject2 = new JSONObject();
        } catch (JSONException e) {
            e = e;
            jSONObject2 = null;
        }
        try {
            if (!TextUtils.isEmpty(str3)) {
                jSONObject2.put("log_extra", str3);
            }
            jSONObject2.put("is_ad_event", ProfileManager.VERSION);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                }
            } else if ("lynx_landing_page".equals(str4)) {
                jSONObject2.put("vessel", "microapp");
            }
            String networkAccessType = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getNetWorkDepend().getNetworkAccessType(context);
            if (!TextUtils.isEmpty(networkAccessType)) {
                jSONObject2.put("nt", networkAccessType);
            }
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ad.bdp21", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend().mobClick(context, "umeng", str4, str2, j, 0L, jSONObject2);
        }
        MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getMonitorDepend().mobClick(context, "umeng", str4, str2, j, 0L, jSONObject2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJII(android.content.Context r16, java.lang.String r17, java.lang.String r18, final java.lang.String r19, final long r20, org.json.JSONObject r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12KF.LJII(android.content.Context, java.lang.String, java.lang.String, java.lang.String, long, org.json.JSONObject):boolean");
    }

    public static boolean LJFF(Context context, String str, String str2, long j, String str3, JSONObject jSONObject, String str4, String str5) throws JSONException {
        String str6;
        boolean z = false;
        if (context == null || TextUtils.isEmpty(str) || !MarketUriUtils.isMarketUri(Uri.parse(str))) {
            return false;
        }
        Uri uri = Uri.parse(str);
        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(context).getAdWebViewDownloadManager();
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        if (j > 0) {
            z = true;
        }
        builder.setIsAd(z);
        builder.setAdId(j);
        builder.setLogExtra(str3);
        builder.setDownloadUrl(str4);
        builder.setDeepLink(new DeepLink(str5, null, null));
        if (TextUtils.isEmpty(str2)) {
            str6 = "lynx_landing_page";
        } else {
            str6 = str2;
        }
        JSONObject json = LIZ(str6).toJson();
        if (json == null) {
            json = new JSONObject();
        }
        try {
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    json.put(next, jSONObject.opt(next));
                }
            } else if ("lynx_landing_page".equals(str6)) {
                json.put("vessel", "microapp");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ad.bdp21", "buadex", "org/json/JSONException", ProfileManager.VERSION);
        }
        builder.setExtra(json);
        return adWebViewDownloadManager.tryOpenMarket(context, uri, builder.build(), LIZ(str2), null);
    }

    public static boolean LJ(Context context, String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, long j, String str7, JSONObject jSONObject) throws JSONException {
        String str8;
        String string = str;
        if (context == null) {
            return false;
        }
        IRouterDepend routerDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getRouterDepend();
        if ((context instanceof Activity) && !TextUtils.isEmpty(string)) {
            try {
                Uri uri = Uri.parse(string);
                if (TextUtils.isEmpty(uri.getQueryParameter("launch_mode"))) {
                    string = uri.buildUpon().appendQueryParameter("launch_mode", "standard").build().toString();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.ad.bdp21", "apsta17laumod1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e(LIZ, e);
            }
        }
        routerDepend.openAdWebUrl(context, string, str2, str7, j, str3, str4, str5, i, i2);
        if (LIZJ(str6)) {
            str8 = "landing_open_url_h5";
        } else {
            str8 = "open_url_h5";
        }
        LIZLLL(context, str6, str8, str7, j, jSONObject);
        return true;
    }
}
