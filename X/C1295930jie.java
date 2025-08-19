package X;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import org.json.JSONObject;

/* renamed from: X.0jie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295930jie {
    public static void LIZ(int i, String str, String str2) {
        if ((!TextUtils.isEmpty(str) && (str.contains("check/in") || str.contains("story") || str.contains("rec/new") || str.contains("follow/feed"))) || i != 8 || !AccountProxyService.userService().isLogin()) {
            return;
        }
        try {
            AccountProxyService.loginService().logout("LoginoutMonitorHelperLancet", "sdk_expired_logout");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorDesc", "api return errorcode==8");
            jSONObject.put("errorUrl", str);
            jSONObject.put("errorCookies", CookiesManagerEntry.getCookie(CookieManager.getInstance(), NetworkUtils.getShareCookieHost(), TokenCert.with("bpea-account_not_login_monitor_getCookie")));
            jSONObject.put("errorResponse", str2);
            TerminalMonitor.monitorCommonLog("aweme_user_logout", "", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.LoginoutMonitorHelper", "com_ss_android_ugc_aweme_utils_LoginoutMonitorHelper_com_ss_android_ugc_aweme_lancet_LoginoutMonitorHelperLancet_interceptUserWithNotLogin", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
