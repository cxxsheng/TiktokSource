package X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545000qCN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final AdLandingPageConfig LIZJ() {
        String strLJIIL;
        InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
        if (interfaceC1549070qIwLIZJ != null && (strLJIIL = interfaceC1549070qIwLIZJ.LJIIL()) != null) {
            return (AdLandingPageConfig) GsonProtectorUtils.fromJson(new Gson(), strLJIIL, AdLandingPageConfig.class);
        }
        return null;
    }

    @JvmStatic
    public static final String LIZLLL(String str) {
        if (str != null && !StringUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javascript:(function () { var JS_AUTOFILL_URL ='");
            sb.append(str);
            sb.append("';var head = document.getElementsByTagName('head')[0]; var script = document.createElement('script'); script.type = 'text/javascript'; script.src = JS_AUTOFILL_URL; head.appendChild(script);})();");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @JvmStatic
    public static final void LIZ(SSWebView sSWebView) {
        if (sSWebView != null) {
            sSWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sSWebView, new WebViewClient());
            ViewParent parent = sSWebView.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, sSWebView);
            }
            try {
                sSWebView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ut.adl16", "deswev", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final String LIZIZ(long j, String str) {
        if (str == null || StringUtils.isEmpty(str) || j <= 0 || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "{{ad_id}}", false, 2, (Object) null)) {
            return null;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "{{ad_id}}", String.valueOf(j), false, 4, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:(function () {    var JS_ACTLOG_URL = '");
        sb.append(strReplace$default);
        sb.append("';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head.appendChild(script);})();");
        return StringBuilderCache.release(sb);
    }
}
