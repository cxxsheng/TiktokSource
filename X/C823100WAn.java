package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* renamed from: X.0WAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823100WAn {
    public final WeakReference<Context> LIZ;

    public C823100WAn(Context context) {
        this.LIZ = new WeakReference<>(context);
    }

    public final void LIZ(WebView webView) {
        if (webView.getSettings() != null) {
            WebSettings settings = webView.getSettings();
            String userAgentString = settings.getUserAgentString();
            if (TextUtils.isEmpty(userAgentString)) {
                userAgentString = "Mozilla/5.0 (Linux; Android 10; Pixel 4 Build/QQ2A.200305.003; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/84.0.4147.125 Mobile Safari/537.36";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(userAgentString);
            sb.append(" ");
            sb.append("adfgsdk/1.0.0");
            GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, StringBuilderCache.release(sb));
        }
        if (this.LIZ.get() != null) {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
            WebSettings settings2 = webView.getSettings();
            settings2.setMediaPlaybackRequiresUserGesture(false);
            settings2.setMixedContentMode(0);
            try {
                settings2.setJavaScriptEnabled(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fee63.we.WebViewSetting", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                settings2.setSupportZoom(false);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.fee63.we.WebViewSetting", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            settings2.setLoadWithOverviewMode(true);
            settings2.setUseWideViewPort(true);
            settings2.setDomStorageEnabled(true);
            settings2.setAllowFileAccess(false);
            settings2.setBlockNetworkImage(false);
            try {
                webView.setLayerType(2, null);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.fee63.we.WebViewSetting", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
            webView.setLongClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(webView, new View.OnLongClickListener() { // from class: X.0514
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, AnonymousClass0514.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(AnonymousClass0514 anonymousClass0514, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(anonymousClass0514.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.fee63.we.WebViewSetting$1", "com_bytedance_feelgood_webview_WebViewSetting$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    anonymousClass0514.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
    }
}
