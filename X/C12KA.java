package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12KA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KA {
    public static final String LIZ = C12KA.class.getSimpleName();
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getAppId());
        sb.append("://mini_app");
        LIZIZ = StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "lynx_landing_page";
        }
        return str.contains("landing_page");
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

    public static void LIZJ(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ad.bdp21", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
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
    public static boolean LJ(android.content.Context r16, java.lang.String r17, java.lang.String r18, final java.lang.String r19, final long r20, org.json.JSONObject r22) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12KA.LJ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, long, org.json.JSONObject):boolean");
    }

    public static boolean LIZLLL(Context context, String str, String str2, long j, String str3, JSONObject jSONObject, String str4, String str5) throws JSONException {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ad.bdp21", "buadex", "org/json/JSONException", ProfileManager.VERSION);
        }
        builder.setExtra(json);
        return adWebViewDownloadManager.tryOpenMarket(context, uri, builder.build(), LIZ(str2), null);
    }
}
