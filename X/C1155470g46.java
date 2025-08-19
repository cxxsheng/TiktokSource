package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0g46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155470g46 {
    public static String LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("url");
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        return uri.getQueryParameter("surl");
    }

    public static String LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("surl");
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        return uri.getQueryParameter("url");
    }

    public static boolean LJIIIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        return true;
    }

    public static String LIZJ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            return URLDecoder.decode(Uri.parse(str).getQueryParameter("surl"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.uri1", "getPolarisLynxOriginUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public static String LIZLLL(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return URLDecoder.decode(uri.getQueryParameter("url"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.uri1", "getPolarisOriginUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return uri.toString();
        }
    }

    public static boolean LJIIIIZZ(String str) {
        try {
            if (TextUtils.isEmpty(str) || !LJIIL(str)) {
                return false;
            }
            return Uri.parse(str).getBooleanQueryParameter("is_floating_bar", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ut.uri1", "isFloatingBarUrl", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIILIIL(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            boolean zLJIILJJIL = LJIILJJIL(uri.getScheme());
            String host = uri.getHost();
            if (!zLJIILJJIL) {
                return false;
            }
            if (!"polaris".equals(host)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.uri1", "isLuckyCatUrl", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZ(WebView webView) {
        if (webView == null) {
            return;
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            userAgentString = "";
        }
        String strAppendCustomUserAgent = LuckyCatConfigManager.getInstance().appendCustomUserAgent(userAgentString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strAppendCustomUserAgent);
        sb.append(" LuckyCatVersionName/");
        sb.append(LuckyCatConfigManager.getInstance().getVersionName());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" LuckyCatVersionCode/");
        sb2.append(LuckyCatConfigManager.getInstance().getVersionCode());
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(webView.getSettings(), StringBuilderCache.release(sb2));
    }

    public static String LJ(String str) {
        if (LJIIJJI(str)) {
            if (LuckyCatConfigManager.getInstance().enableBulletContainer(str)) {
                return "new_popup";
            }
            return "old_popup";
        }
        if (LJIIL(str)) {
            if (LuckyCatConfigManager.getInstance().enableBulletContainer(str)) {
                return "new_lynx";
            }
            return "old_lynx";
        }
        if (LJII(str)) {
            return "new_h5";
        }
        if (LJIIJ(str)) {
            return "old_h5";
        }
        return "unKnown";
    }

    public static boolean LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        if (!LJIILJJIL(scheme) || !TextUtils.equals(host, "polaris") || (!TextUtils.equals("/webview", path) && !TextUtils.equals("/webview_popup", path) && !TextUtils.equals("/webview/", path) && !TextUtils.equals("/webview_popup/", path))) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            boolean zLJIILJJIL = LJIILJJIL(uri.getScheme());
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            String str2 = "";
            if (pathSegments.size() > 0) {
                str2 = pathSegments.get(0);
            }
            if (!zLJIILJJIL || !"polaris".equals(host)) {
                return false;
            }
            if (!TextUtils.isEmpty(str2)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.uri1", "isLuckyCatH5Url", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static boolean LJIIJJI(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        boolean zLJIILJJIL = LJIILJJIL(uri.getScheme());
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() > 0) {
            str2 = pathSegments.get(0);
        } else {
            str2 = "";
        }
        if (!zLJIILJJIL || !"polaris".equals(host)) {
            return false;
        }
        if (!"lynx_popup".equals(str2) && !"lynxview_popup".equals(str2)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIL(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            boolean zLJIILJJIL = LJIILJJIL(uri.getScheme());
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            String str2 = "";
            if (pathSegments.size() > 0) {
                str2 = pathSegments.get(0);
            }
            if (!zLJIILJJIL || !"polaris".equals(host)) {
                return false;
            }
            if (!"lynx".equals(str2) && !"lynxview".equals(str2)) {
                if (!"lynx_page".equals(str2)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.ut.uri1", "isLuckyCatLynxUrl", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIILJJIL(String str) {
        List<String> list;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("sslocal".equals(str)) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(LuckyCatConfigManager.getInstance().getAppId());
        if (str.equals(StringBuilderCache.release(sb))) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("polaris");
        sb2.append(LuckyCatConfigManager.getInstance().getAppId());
        if (str.equals(StringBuilderCache.release(sb2))) {
            return true;
        }
        C1156550g5q appInfo = LuckyCatConfigManager.getInstance().getAppInfo();
        if (appInfo != null && (list = appInfo.LJI) != null && list.size() > 0) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String LIZIZ(String str, String str2) {
        String strRelease;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str.contains("?")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("?");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(str2);
            return StringBuilderCache.release(sb3);
        }
        return str;
    }
}
