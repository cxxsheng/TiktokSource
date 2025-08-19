package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.model.OpenAppResult;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ZM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZM {
    public static final String LIZ = C11ZM.class.getSimpleName();

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C11XA r5) throws org.json.JSONException {
        /*
            X.11ZR r0 = X.C11ZR.LIZ()
            r0.getClass()
            boolean r0 = X.C11ZR.LIZJ()
            r3 = 2
            if (r0 == 0) goto L1e
            X.11ZR r4 = X.C11ZR.LIZ()
            X.11UI r0 = r5.LIZ
            long r1 = r0.LIZ
            java.lang.String r0 = r0.LJ
            boolean r0 = r4.LIZIZ(r1, r0)
            if (r0 == 0) goto L32
        L1e:
            X.11ZR r0 = X.C11ZR.LIZ()
            r0.getClass()
            com.ss.android.socialbase.downloader.setting.DownloadSetting r2 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()
            java.lang.String r1 = "click_event_switch"
            r0 = 0
            int r0 = r2.optInt(r1, r0)
            if (r0 != r3) goto L3e
        L32:
            com.bytedance.android.gamecp.download.event.AdEventHandler r2 = X.C19531211Mt.LIZ
            X.11UI r0 = r5.LIZ
            long r0 = r0.LIZ
            r2.getClass()
            com.bytedance.android.gamecp.download.event.AdEventHandler.LIZLLL(r0, r3)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ZM.LIZ(X.11XA):void");
    }

    public static boolean LIZJ(C11XA c11xa, int i) throws JSONException {
        if (i == 4) {
            return false;
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        C11XF c11xf = c11xa.LIZIZ;
        if (c11xf == null || c11xf.LJIIIIZZ != 0 || c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("link_ad_click_event") != 1) {
            return false;
        }
        C11UI c11ui = c11xa.LIZ;
        if (c11ui != null) {
            c11ui.LJJJIL = 4;
        }
        AdEventHandler adEventHandler = C19531211Mt.LIZ;
        long j = c11ui.LIZ;
        adEventHandler.getClass();
        AdEventHandler.LIZLLL(j, 0);
        return true;
    }

    public static void LJII(boolean z, C11XA c11xa, String str) {
        JSONObject jSONObject = new JSONObject();
        C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_result", Integer.valueOf(z ? 1 : 0));
        C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_scene", 2);
        if (!TextUtils.isEmpty(str)) {
            C11ZL.LJJIIJ(jSONObject, "open_url", str);
        }
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, "bdal_market_click_id_applink_opt_success", jSONObject);
    }

    public static void LJIIIIZZ(JSONObject jSONObject, C11XA c11xa, AppLinkResult appLinkResult) {
        if (appLinkResult != null) {
            C11ZL.LJJIIJ(jSONObject, "real_applink_result_message", Integer.valueOf(appLinkResult.LIZIZ));
        }
        C11ZL.LJJIIJ(jSONObject, "open_installed_app_sign", 1);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, "bdal_download_app_link_result_failed", jSONObject);
    }

    public static void LIZIZ(C11XA c11xa, String str, JSONObject jSONObject) {
        String str2;
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(c11xa.LIZ.LIZ);
        if (c11xaLJFF != null) {
            int i = c11xaLJFF.LJJLIIIJL + 1;
            c11xaLJFF.LJJLIIIJL = i;
            C11ZL.LJJIIJ(jSONObject, "applink_event_send_count", Integer.valueOf(i));
        }
        String[] strArr = new String[2];
        C11UK c11uk = c11xa.LIZ.LJII;
        if (c11uk != null) {
            str2 = c11uk.LIZJ;
        } else {
            str2 = null;
        }
        strArr[0] = str2;
        strArr[1] = "open_url_not_exist";
        C11ZL.LJJIIJ(jSONObject, "open_url", C11UP.LIZIZ(strArr));
        C11ZL.LJJIIJ(jSONObject, "applink_source", str);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, "bdal_download_applink_before_handle_click", jSONObject);
    }

    public static boolean LJ(Context context, JSONObject jSONObject, C11XA c11xa, Intent intent) {
        boolean z;
        boolean z2;
        int i;
        C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_sigh", 1);
        BizLineType bizLineType = c11xa.LIZ.LJJJJLL;
        C12VO c12vo = new C12VO();
        C11UI c11ui = c11xa.LIZ;
        c12vo.LIZ.LIZIZ = c11ui.LIZ;
        String str = c11ui.LJ;
        if (str == null) {
            str = "";
        }
        c12vo.LJFF(str);
        if (c11xa.LIZIZ.LJIIIIZZ != 0) {
            z = true;
        } else {
            z = false;
        }
        c12vo.LIZ.LJIIIIZZ = z;
        c12vo.LJI(c11xa.LIZ.LJFF);
        Intrinsics.checkNotNullParameter(intent, "intent");
        c12vo.LIZ.LJIILIIL = intent;
        c12vo.LIZJ(2);
        if (bizLineType == null) {
            bizLineType = BizLineType.DEFAULT;
        }
        c12vo.LIZIZ(bizLineType);
        c12vo.LIZLLL(c11xa.LIZJ.LJIJ);
        c12vo.LJ(c11xa.LIZJ.LJIJI);
        C12VK c12vkLIZ = c12vo.LIZ();
        AppLinkEventConfig appLinkEventConfigLIZIZ = C11ZQ.LIZIZ(c11xa, jSONObject);
        String str2 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("跳转中转Activity传递clickId场景,使用调起SDK完成调起操作并发送埋点 ");
        JSONObject jSONObject2 = new JSONObject();
        if (c12vkLIZ != null) {
            jSONObject2 = C11UP.LIZLLL(jSONObject2, c12vkLIZ.LIZ());
        }
        if (appLinkEventConfigLIZIZ != null) {
            jSONObject2 = C11UP.LIZLLL(jSONObject2, appLinkEventConfigLIZIZ.LIZ());
        }
        sb.append(jSONObject2);
        C11W1.LJ(str2, "realTryOpenBridgeActivity", StringBuilderCache.release(sb));
        try {
            C19808412Vj.LIZ.getClass();
            AppLinkResult appLinkResultLIZIZ = C19808412Vj.LIZIZ(context, c12vkLIZ, appLinkEventConfigLIZIZ, null);
            int i2 = appLinkResultLIZIZ.LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i = 1;
            } else {
                i = 0;
            }
            C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_result", Integer.valueOf(i));
            if (!z2) {
                C11W1.LJ(str2, "realTryOpenBridgeActivity", "调起SDK接口返回了失败的结果");
                LJIIIIZZ(jSONObject, c11xa, appLinkResultLIZIZ);
            }
            return z2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.applink.AdInstalledAppOpenProcessor", "realTryOpenBridgeActivity", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(false, true, e, "调起中转Activity的过程中发生异常");
            C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_exception", 1);
            C11ZL.LJJIIJ(jSONObject, "bridge_activity_applink_opt_exception_msg", e.getMessage());
            LJIIIIZZ(jSONObject, c11xa, null);
            return false;
        }
    }

    public static OpenAppResult LJFF(Context context, C11XA c11xa, String str, JSONObject jSONObject) {
        C11ZY c11zyLIZ;
        AppLinkResult appLinkResultLIZJ;
        int i;
        boolean zLJJI = C11ZL.LJJI(context, str);
        String str2 = LIZ;
        if (zLJJI) {
            JSONObject jSONObjectLIZLLL = C11UP.LIZLLL(C11ZL.LJIILIIL(c11xa), jSONObject);
            C12VK c12vkLIZJ = C11ZQ.LIZJ(c11xa, str);
            if (C11X4.LJI(c11xa, str) && C11X4.LJFF(c11xa)) {
                JSONObject jSONObject2 = new JSONObject();
                C11ZL.LJJIIJ(jSONObject2, "taobao_applink_opt_scene", 5);
                C11YS.LJIJJLI(c11xa, c12vkLIZJ, jSONObject2);
            }
            AppLinkEventConfig appLinkEventConfigLIZIZ = C11ZQ.LIZIZ(c11xa, jSONObjectLIZLLL);
            if (C11X4.LJIILIIL(c11xa).optInt("open_package_mode") == 1 && c11xa.LIZJ.LJIIIZ) {
                c11zyLIZ = C11ZQ.LIZ(2, false);
            } else {
                c11zyLIZ = null;
            }
            try {
                C19808412Vj.LIZ.getClass();
                appLinkResultLIZJ = C19808412Vj.LIZJ(c12vkLIZJ, appLinkEventConfigLIZIZ, c11zyLIZ, null);
                i = appLinkResultLIZJ.LIZ;
                AppLinkResult.Type.Companion.getClass();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.applink.AdInstalledAppOpenProcessor", "realDoOpenByPackage", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(false, true, e, "包名调起过程中抛出异常");
                C11ZL.LJJIIJ(jSONObjectLIZLLL, "open_package_name_applink_exception", 1);
                C11ZL.LJJIIJ(jSONObjectLIZLLL, "open_package_name_applink_exception_msg", e.getMessage());
                LJIIIIZZ(jSONObjectLIZLLL, c11xa, null);
            }
            if (i == 1) {
                C11W1.LJ(str2, "realTryOpenByPackage", "尝试用包名调起成功");
                return new OpenAppResult(3, 0);
            }
            C11W1.LJ(str2, "realDoOpenByPackage", "调起SDK接口返回了失败的结果");
            LJIIIIZZ(jSONObjectLIZLLL, c11xa, appLinkResultLIZJ);
            C11W1.LJ(str2, "realTryOpenByPackage", "尝试用包名调起失败");
            return new OpenAppResult(4, 0);
        }
        C11W1.LJ(str2, "realTryOpenByPackage", "目标app未安装，调起失败");
        return new OpenAppResult(4, 0);
    }

    public static OpenAppResult LJI(Context context, C11XA c11xa, String str, JSONObject jSONObject) {
        boolean z;
        C11ZY c11zyLIZ;
        AppLinkResult appLinkResultLJ;
        int i;
        String strLIZIZ;
        boolean zLJJI = C11ZL.LJJI(context, c11xa.LIZ.LJFF);
        String str2 = LIZ;
        if (zLJJI) {
            JSONObject jSONObjectLIZLLL = C11UP.LIZLLL(C11ZL.LJIILIIL(c11xa), jSONObject);
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            Uri uriBuild = Uri.parse(str);
            if (C11ZS.LIZ(uriBuild)) {
                C11W1.LJ(str2, "realDoOpenByUrl", "在调起场景传递了商店链接,不符合预期,但不阻塞");
                C11ZL.LJJIIJ(jSONObjectLIZLLL, "open_url_is_market_url", 1);
                uriBuild = Uri.parse(str);
                if (uriBuild != null && DownloadSetting.obtainGlobal().optInt("joint_ignore_intercept_in_scheme", 0) == 1) {
                    String scheme = uriBuild.getScheme();
                    List<String> pathSegments = uriBuild.getPathSegments();
                    C11PA c11pa2 = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                    if (c11pa2 != null && c11pa2.getTTDownloaderAdSettings().optInt("market_scheme_opt") == 1 && RomUtils.isSamsung() && "samsungapps".equals(scheme) && pathSegments != null && pathSegments.size() == 1) {
                        strLIZIZ = pathSegments.get(0);
                    } else {
                        strLIZIZ = C11UP.LIZIZ(uriBuild.getQueryParameter("id"), uriBuild.getQueryParameter("packagename"), uriBuild.getQueryParameter("pkg"), uriBuild.getQueryParameter(Constants.PACKAGE_NAME), uriBuild.getQueryParameter("appId"));
                    }
                    if (strLIZIZ == null) {
                        C1303280juV.LIZ.getClass();
                        C19555011Vx.LJ(false, true, "jointIgnoreIntercept package = null");
                    } else {
                        C11UM c11umLIZLLL = C11MF.LIZ.LIZLLL(strLIZIZ);
                        if (c11umLIZLLL == null) {
                            C1303280juV.LIZ.getClass();
                            C19555011Vx.LJ(false, true, "jointIgnoreIntercept downloadModel = null");
                        } else if (C11YS.LIZIZ(c11umLIZLLL)) {
                            uriBuild = uriBuild.buildUpon().appendQueryParameter("ignoreIntercept", ProfileManager.VERSION).build();
                        }
                    }
                }
            }
            String openUrl = uriBuild.toString();
            BizLineType bizLineType = c11xa.LIZ.LJJJJLL;
            C12VO c12vo = new C12VO();
            C11UI c11ui = c11xa.LIZ;
            c12vo.LIZ.LIZIZ = c11ui.LIZ;
            String str3 = c11ui.LJ;
            if (str3 == null) {
                str3 = "";
            }
            c12vo.LJFF(str3);
            if (c11xa.LIZIZ.LJIIIIZZ != 0) {
                z = true;
            } else {
                z = false;
            }
            c12vo.LIZ.LJIIIIZZ = z;
            c12vo.LJI(c11xa.LIZ.LJFF);
            Intrinsics.checkNotNullParameter(openUrl, "openUrl");
            c12vo.LIZ.LJFF = openUrl;
            c12vo.LIZJ(2);
            if (bizLineType == null) {
                bizLineType = BizLineType.DEFAULT;
            }
            c12vo.LIZIZ(bizLineType);
            c12vo.LIZLLL(c11xa.LIZJ.LJIJ);
            c12vo.LJ(c11xa.LIZJ.LJIJI);
            C12VK c12vkLIZ = c12vo.LIZ();
            if (C11X4.LJ(c11xa, uriBuild.getScheme()) && C11X4.LJFF(c11xa)) {
                JSONObject jSONObject2 = new JSONObject();
                C11ZL.LJJIIJ(jSONObject2, "taobao_applink_opt_scene", 6);
                C11YS.LJIJJLI(c11xa, c12vkLIZ, jSONObject2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("触发调起接口时传入的extJson为:");
            sb.append(jSONObjectLIZLLL);
            C11W1.LJ(str2, "realDoOpenByUrl", StringBuilderCache.release(sb));
            AppLinkEventConfig appLinkEventConfigLIZIZ = C11ZQ.LIZIZ(c11xa, jSONObjectLIZLLL);
            C11WO c11wo = (C11WO) C19565611Zz.LIZIZ(C11WO.class);
            if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("open_url_mode") == 0 && c11wo != null && c11wo.isAppBackground() && Build.VERSION.SDK_INT >= 26 && c11xa.LIZJ.LJIIIZ) {
                c11zyLIZ = C11ZQ.LIZ(2, false);
            } else {
                c11zyLIZ = C11ZQ.LIZ(3, c11xa.LJLILLLLZI);
            }
            try {
                C19808412Vj.LIZ.getClass();
                appLinkResultLJ = C19808412Vj.LJ(context, c12vkLIZ, appLinkEventConfigLIZIZ, c11zyLIZ, null);
                i = appLinkResultLJ.LIZ;
                AppLinkResult.Type.Companion.getClass();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.applink.AdInstalledAppOpenProcessor", "realDoOpenByUrl", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(false, true, e, "url调起过程中抛出异常");
                C11ZL.LJJIIJ(jSONObjectLIZLLL, "open_url_applink_exception", 1);
                C11ZL.LJJIIJ(jSONObjectLIZLLL, "open_url_applink_exception_msg", e.getMessage());
                LJIIIIZZ(jSONObjectLIZLLL, c11xa, null);
            }
            if (i == 1) {
                C11W1.LJ(str2, "realTryOpenByUrl", "尝试用url调起成功");
                return new OpenAppResult(1, 0);
            }
            C11W1.LJ(str2, "realDoOpenByUrl", "调起SDK接口返回了失败的结果");
            LJIIIIZZ(jSONObjectLIZLLL, c11xa, appLinkResultLJ);
            C11W1.LJ(str2, "realTryOpenByUrl", "调起SDK闭环实现了包名调起兜底url调起的能力，在这里依然返回失败代表包名调起也已经失败了");
            return new OpenAppResult(4, 0);
        }
        C11W1.LJ(str2, "realTryOpenByUrl", "目标app未安装,调起失败");
        return new OpenAppResult(2, 0);
    }

    public static Intent LIZLLL(Context context, C11XA c11xa, String str, int i, String str2) {
        String strOptString;
        C11XE c11xe;
        String strOptString2 = "org/json/JSONException";
        if (c11xa.LIZ.LIZJ) {
            boolean z = false;
            if (C11X4.LJIILIIL(c11xa).optInt("app_link_market_open_add_info", 0) == 1 && (C11X4.LJIILIIL(c11xa).optInt("allow_package_download_applink_jump_bridge_activity", 0) == 1 || ((c11xe = c11xa.LIZJ) != null && c11xe.LIZIZ == 2))) {
                C11UI c11ui = c11xa.LIZ;
                try {
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInsideHelper", "getClickIdFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (!TextUtils.isEmpty(c11ui.LJ)) {
                    strOptString = new JSONObject(c11ui.LJ).optString("clickid");
                } else {
                    strOptString = null;
                }
                C11UI c11ui2 = c11xa.LIZ;
                try {
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadInsideHelper", "getIntentExtraFromLogExtra", strOptString2, ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                if (!TextUtils.isEmpty(c11ui2.LJ)) {
                    strOptString2 = new JSONObject(c11ui2.LJ).optString("intent_extra");
                } else {
                    strOptString2 = null;
                }
                Intent intent = new Intent();
                intent.setClassName(str, "com.bytedance.ads.convert.BDBridgeActivity");
                if ((C11X4.LJIILIIL(c11xa).optInt("market_applink_opt_bugfix_enable", 1) != 1 && C11ZL.LJJIIZ()) || context.getPackageManager().resolveActivity(intent, 0) != null) {
                    z = true;
                }
                if (!TextUtils.isEmpty(strOptString) && z) {
                    intent.setClassName(str, "com.bytedance.ads.convert.BDBridgeActivity");
                    intent.putExtra("click_id", strOptString);
                    if (!(context instanceof Activity)) {
                        intent.setFlags(268435456);
                    }
                    if (!TextUtils.isEmpty(strOptString2)) {
                        intent.putExtra("intent_extra", strOptString2);
                    }
                    if (i == 2 && !TextUtils.isEmpty(str2)) {
                        intent.putExtra("open_url", str2);
                    }
                    return intent;
                }
            }
        }
        return null;
    }
}
