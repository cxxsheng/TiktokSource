package X;

import android.content.Context;
import android.webkit.WebView;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.settings.WebRedirectHttpsConvert;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533240ptP extends AbstractC1533270ptS {
    public static final C1533240ptP LIZJ = new C1533240ptP();

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.ILoadURLProcessorV2
    public final String onLoadUrl(WebView webView, String str) {
        C0IRF c0irf;
        Intrinsics.checkNotNullParameter(webView, "webView");
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            c0irf = C0IRG.LIZ;
            C0IRF c0irf2 = (C0IRF) settingsManager.getValueSafely("webview_loadurl_force_https", C0IRF.class, c0irf);
            if (c0irf2 != null) {
                c0irf = c0irf2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.web74", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c0irf = C0IRG.LIZ;
        }
        if (c0irf.LIZ()) {
            AbstractC1533270ptS.LIZJ(webView).LIZIZ();
            ISecLinkService iSecLinkServiceLJIIJJI = SecLinkServiceImpl.LJIIJJI();
            Context context = webView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLJFF = iSecLinkServiceLJIIJJI.LJFF(context, str);
            if (!C490701os.LIZ(str, strLJFF)) {
                Task.callInBackground(new CallableC1236210iAK(webView, str, "GET"));
            }
            str = strLJFF;
        }
        return super.onLoadUrl(webView, str);
    }

    @Override // X.AbstractC1533270ptS, com.bytedance.ies.security.processor.IWebApiProcessorV2
    public final boolean shouldOverrideUrlLoading(final WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (((C960130az2) WebRedirectHttpsConvert.LIZIZ.getValue()).LIZ()) {
            AbstractC1533270ptS.LIZJ(webView).LIZIZ();
            ISecLinkService iSecLinkServiceLJIIJJI = SecLinkServiceImpl.LJIIJJI();
            Context context = webView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final String strLJFF = iSecLinkServiceLJIIJJI.LJFF(context, str);
            if (strLJFF != null && !C490701os.LIZ(str, strLJFF)) {
                Task.delay(100L).continueWith(new Continuation() { // from class: X.0HlS
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, strLJFF);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                Task.callInBackground(new CallableC1236210iAK(webView, str, "REDIRECT"));
                return true;
            }
        }
        return LIZLLL().shouldOverrideUrlLoading(webView, str);
    }
}
