package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817720Vvj extends AbstractC1506330pC0 {
    public final String a;
    public final HashMap<String, String> b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C817720Vvj(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openTransparentWebview";
        this.b = new HashMap<>();
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        ViewGroup viewGroup;
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("schema");
        int i2 = 0;
        boolean zOptBoolean = params.optBoolean("debug", false);
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("header");
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.b.put(next, jSONObjectOptJSONObject.optString(next));
        }
        final Activity activityLIZ = C0VVO.LIZ(getContext());
        if (activityLIZ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                WebView webView = new WebView(activityLIZ);
                System.out.println(zOptBoolean);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.0JS7
                    @Override // android.webkit.WebViewClient
                    public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
                    }

                    public final boolean LIZ(WebView webView2, String str) {
                        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "weixin://wap/pay?", false, 2, null)) {
                            try {
                                Activity activity = activityLIZ;
                                Intent intent = new Intent();
                                intent.setAction("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                                return true;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com2.OpenTransparentWebViewMethod$transparentWebView$1$1", "com_ss_android_ugc_aweme_bullet_bridge_commerce_OpenTransparentWebViewMethod$transparentWebView$1$1__shouldOverrideUrlLoading$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        return super.shouldOverrideUrlLoading(webView2, str);
                    }

                    @Override // android.webkit.WebViewClient
                    public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                        if (C0WN4.LIZIZ(webView2, HostLancetType.WebViewLancet)) {
                            return LIZJ(this, webView2, str);
                        }
                        if (LIZJ(this, webView2, str)) {
                            return true;
                        }
                        try {
                            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView2, str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.com2.OpenTransparentWebViewMethod$transparentWebView$1$1", "com_ss_android_ugc_aweme_bullet_bridge_commerce_OpenTransparentWebViewMethod$transparentWebView$1$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }

                    public static boolean LIZIZ(C0JS7 c0js7, WebView webView2, String str) {
                        if (C0WN4.LIZIZ(webView2, HostLancetType.SecLinkLancet)) {
                            return c0js7.LIZ(webView2, str);
                        }
                        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                            System.nanoTime();
                            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView2, str);
                            System.nanoTime();
                            if (zShouldOverrideUrlLoading) {
                                return true;
                            }
                        }
                        return c0js7.LIZ(webView2, str);
                    }

                    public static boolean LIZJ(C0JS7 c0js7, WebView webView2, String str) {
                        if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                            return LIZIZ(c0js7, webView2, str);
                        }
                        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView2, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c0js7.getClass().getCanonicalName());
                        sb.append("@");
                        sb.append(c0js7.hashCode());
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                        sb2.append(!zShouldOverrideUrlLoading);
                        sb2.append(" url: ");
                        sb2.append(str);
                        StringBuilderCache.release(sb2);
                        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView2, str)) {
                            return true;
                        }
                        return LIZIZ(c0js7, webView2, str);
                    }
                });
                int i3 = -1;
                if (zOptBoolean) {
                    i = -1;
                } else {
                    i = 1;
                    i3 = 1;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i3);
                layoutParams.gravity = 17;
                viewGroup.addView(webView, layoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, strOptString, this.b);
                i2 = 1;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i2);
        iReturn.onRawSuccess(jSONObject);
    }
}
