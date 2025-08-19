package X;

import android.text.TextUtils;
import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0JQ1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JQ1 {
    public final WebSettings LIZ;

    public final void LIZ() {
        String property;
        String string;
        String string2;
        this.LIZ.setJavaScriptEnabled(true);
        this.LIZ.setDisplayZoomControls(false);
        this.LIZ.setAllowContentAccess(true);
        this.LIZ.setSupportZoom(false);
        this.LIZ.setBuiltInZoomControls(false);
        WebSettings webSettings = this.LIZ;
        if (!TextUtils.isEmpty(C19819012Zl.LIZIZ)) {
            string2 = C19819012Zl.LIZIZ;
        } else {
            String uaName = HostAppInfoUtil.getInstance().getUaName();
            String pluginVersion = HostAppInfoUtil.getInstance().getPluginVersion();
            String updateVersionStr = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
            if (TextUtils.isEmpty(updateVersionStr)) {
                updateVersionStr = "1.0.0";
            }
            if (!TextUtils.isEmpty(C19819012Zl.LIZ)) {
                string = C19819012Zl.LIZ;
            } else {
                try {
                    property = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(HostAppInfoUtil.getHostApplication());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ToolUtils", "getSystemUA", "java/lang/Exception", ProfileManager.VERSION);
                    property = System.getProperty("http.agent");
                }
                StringBuffer stringBuffer = new StringBuffer();
                int length = property.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = property.charAt(i);
                    if (cCharAt > 31 && cCharAt < 127) {
                        stringBuffer.append(cCharAt);
                    } else {
                        stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                    }
                }
                string = stringBuffer.toString();
                C19819012Zl.LIZ = string;
            }
            StringBuilder sb = new StringBuilder(string);
            if (!TextUtils.isEmpty(uaName)) {
                sb.append(" ");
                sb.append(uaName);
                sb.append("/");
            }
            sb.append(DevicesUtil.getVersion(HostAppInfoUtil.getHostApplication()));
            sb.append(" ToutiaoMicroApp/");
            sb.append(updateVersionStr);
            if (!TextUtils.isEmpty(pluginVersion)) {
                sb.append(" PluginVersion/");
                sb.append(pluginVersion);
            }
            string2 = sb.toString();
            C19819012Zl.LIZIZ = string2;
        }
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(webSettings, string2);
        this.LIZ.setSavePassword(false);
        this.LIZ.setPluginState(WebSettings.PluginState.ON);
        this.LIZ.setCacheMode(-1);
        this.LIZ.setGeolocationEnabled(true);
        this.LIZ.setAllowFileAccess(true);
        this.LIZ.setDatabaseEnabled(true);
        this.LIZ.setAllowFileAccessFromFileURLs(false);
        this.LIZ.setAllowUniversalAccessFromFileURLs(false);
        this.LIZ.setDefaultTextEncodingName("utf-8");
        this.LIZ.setTextZoom(100);
        this.LIZ.setMixedContentMode(0);
    }

    public C0JQ1(WebSettings webSettings) {
        this.LIZ = webSettings;
    }
}
