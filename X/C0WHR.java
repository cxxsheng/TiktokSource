package X;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WHR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHR {
    public final WeakReference<Context> LIZ;
    public boolean LIZIZ = true;

    public C0WHR(Context context) {
        this.LIZ = new WeakReference<>(context);
    }

    public final void LIZ(WebView webView) {
        WebSettings settings;
        if (webView == null || this.LIZ.get() == null || (settings = webView.getSettings()) == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.ui.we.ssw", "app1", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            HoneyCombV11Compat.setDisplayZoomControl(settings, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.new3.ui.we.ssw", "app1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        settings.setSavePassword(false);
        settings.setTextZoom(100);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(SettingsManager.getInstance().getBooleanValue("allow_file_access", true));
        settings.setBlockNetworkImage(false);
        if (!this.LIZIZ) {
            try {
                ViewCompat.setLayerType(webView, 1, null);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.new3.ui.we.ssw", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        JellyBeanMR1V17Compat.setMediaPlaybackRequiresUserGesture(webView.getSettings(), true);
        webView.setLongClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(webView, new C0WD1(webView));
        Context context = webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZIZ = C1534780pvt.LIZIZ(context, webView);
        if (!StringUtils.isEmpty(strLIZIZ)) {
            GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(webView.getSettings(), strLIZIZ);
        }
        LollipopV21Compat.setMixedContentMode(webView.getSettings(), 0);
        LollipopV21Compat.setAcceptThirdPartyCookies(webView, true);
    }
}
