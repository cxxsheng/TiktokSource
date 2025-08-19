package X;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.ui.webview.IUserAgentService;
import com.ss.android.newmedia.ui.webview.UserAgentService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534780pvt {
    public static boolean LIZ;

    public static String LIZ() {
        String customUserAgent;
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-crossplatform_ua_get_network_type");
        IUserAgentService iUserAgentService = (IUserAgentService) UserAgentService.LIZ.getValue();
        String strRelease = "";
        if (iUserAgentService != null && (customUserAgent = iUserAgentService.getCustomUserAgent(tokenCertWith)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(customUserAgent);
            strRelease = StringBuilderCache.release(sb);
        }
        Locale locale = Locale.getDefault();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(" ByteLocale/");
        sb2.append(locale.toLanguageTag());
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(" Region/");
        sb3.append(RegionHelper.LIZIZ());
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        sb4.append(" AppSkin/");
        sb4.append(SkinHelper.getSkinType());
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease4);
        sb5.append(" AppTheme/");
        sb5.append(TiktokSkinHelper.currentSkinName());
        return StringBuilderCache.release(sb5);
    }

    public static String LIZIZ(Context context, WebView webview) throws JSONException {
        String userAgentString;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webview, "webview");
        long jUptimeMillis = SystemClock.uptimeMillis();
        WebSettings settings = webview.getSettings();
        if (settings != null) {
            userAgentString = settings.getUserAgentString();
        } else {
            userAgentString = null;
        }
        if (!StringUtils.isEmpty(userAgentString)) {
            C1534790pvu.LIZ = userAgentString;
        } else if (!StringUtils.isEmpty(C1534790pvu.LIZ)) {
            userAgentString = C1534790pvu.LIZ;
        } else {
            String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context);
            C1534790pvu.LIZ = webViewDefaultUserAgent;
            if (!StringUtils.isEmpty(webViewDefaultUserAgent)) {
                userAgentString = C1534790pvu.LIZ;
            } else {
                boolean z = C1534790pvu.LIZIZ;
                userAgentString = C1534790pvu.LIZ;
            }
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (!LIZ) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tt_webview_getua_time", jUptimeMillis2);
                if (TTWebSdk.isTTWebView()) {
                    str = "TTWebView";
                } else {
                    str = "SystemWebView";
                }
                jSONObject.put("tt_webview_type", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.ui.we.use95", "recl", "org/json/JSONException", ProfileManager.VERSION);
            }
            LIZ = true;
            TerminalMonitor.monitorCommonLog("ttwebview_ua_monitor", jSONObject);
        }
        if (userAgentString == null) {
            userAgentString = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(userAgentString);
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }
}
