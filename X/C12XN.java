package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdRouteOutCertUtils;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12XN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XN {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostInfo().getAppId());
        sb.append("://mini_app");
        LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZ(Context context, String str) {
        if ((context instanceof Activity) && !TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                if (TextUtils.isEmpty(uri.getQueryParameter("launch_mode"))) {
                    str = uri.buildUpon().appendQueryParameter("launch_mode", "standard").build().toString();
                    return str;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.min27", "apsta17laumod1", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("MiniAppAdOpenUtils", e);
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0052, code lost:
    
        if (0 != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f8, code lost:
    
        if (r12.get() == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r21, com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo r22, java.lang.Boolean r23) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12XN.LIZJ(android.content.Context, com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo, java.lang.Boolean):void");
    }

    public static void LIZIZ(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (context == null) {
            return;
        }
        if (jSONObject2 == null) {
            jSONObject2 = null;
            try {
                jSONObject2 = new JSONObject();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.min27", "pucomext1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            jSONObject2.put("log_extra", str2);
        }
        jSONObject2.put("is_ad_event", ProfileManager.VERSION);
        String networkAccessType = MiniGameService.inst().getNetWorkDepend().getNetworkAccessType(context);
        if (!TextUtils.isEmpty(networkAccessType)) {
            jSONObject2.put("nt", networkAccessType);
        }
        MiniAppAdRouteOutCertUtils.LIZ.getClass();
        MiniAppAdRouteOutCertUtils.LIZ(str, jSONObject2);
        MiniGameService.inst().getMonitorDepend().mobClick(context, "umeng", str3, str, j, 0L, jSONObject2);
    }
}
