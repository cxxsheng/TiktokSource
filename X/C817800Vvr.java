package X;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeConfig;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.method.AbsAppBridgeModule;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817800Vvr extends AbsAppBridgeModule {
    public final WebView LIZ;
    public WeakReference<Activity> LIZIZ;

    @Override // com.bytedance.sdk.bridge.method.AbsAppBridgeModule
    public final void alert(IBridgeContext iBridgeContext, String str, String str2, String str3, String str4, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.bridge.method.AbsAppBridgeModule
    public final BridgeResult checkLoginSatusSync(IBridgeContext iBridgeContext) {
        return null;
    }

    @Override // com.bytedance.sdk.bridge.method.AbsAppBridgeModule
    public final void login(IBridgeContext iBridgeContext) {
    }

    @Override // com.bytedance.sdk.bridge.method.AbsAppBridgeModule
    public final void toast(IBridgeContext iBridgeContext, String str, String str2, JSONObject jSONObject) {
    }

    public final Activity LIZ() {
        WeakReference<Activity> weakReference = this.LIZIZ;
        if (weakReference != null && weakReference.get() != null) {
            return this.LIZIZ.get();
        }
        return null;
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.hideLoading")
    private void hideLoading(@BridgeContext IBridgeContext iBridgeContext) {
        C811140Vl7.LIZJ().LIZIZ(new Runnable() { // from class: X.0VlB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C811140Vl7.LIZJ().LIZIZ != null) {
                    C811140Vl7.LIZJ().LIZIZ.dismissLoading();
                }
            }
        });
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.isSmsAvailable")
    private void isSmsAvailable(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            iBridgeContext.callback(BridgeResult.Companion.createSuccessResult());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule", "isSmsAvailable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.showLoading")
    private void showLoading(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") final String str) {
        C811140Vl7.LIZJ().LIZIZ(new Runnable() { // from class: X.0VlD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.LIZ() != null && C811140Vl7.LIZJ().LIZIZ != null) {
                    C811140Vl7.LIZJ().LIZIZ.showLoading(str);
                }
            }
        });
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.toast")
    private void toast(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") final String str) {
        C811140Vl7.LIZJ().LIZIZ(new Runnable() { // from class: X.0VlE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activityLIZ = this.b.LIZ();
                if (activityLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activityLIZ, str, 0));
                }
            }
        });
    }

    public C817800Vvr(Activity activity, WebView webView) throws JSONException {
        if (webView == null) {
            return;
        }
        this.LIZ = webView;
        if (activity != null) {
            this.LIZIZ = new WeakReference<>(activity);
        }
        BridgeConfig.Builder builder = new BridgeConfig.Builder();
        builder.isDebug(Boolean.TRUE);
        builder.setIgnoreNameSpace(Boolean.FALSE);
        BridgeManager.INSTANCE.config(builder.build());
        JsBridgeManager.INSTANCE.delegateJavaScriptInterface(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.0Vvq
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
                if (C811140Vl7.LIZJ().LIZIZ != null) {
                    C811140Vl7.LIZJ().LIZIZ.dismissLoading();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.WebViewLancet)) {
                    return LIZIZ(this, webView2, str);
                }
                if (LIZIZ(this, webView2, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView2, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule$1", "com_bytedance_sdk_account_twice_verify_js_TwiceVerifyJSModule$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                super.onPageStarted(webView2, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView2, webResourceRequest, webResourceError);
                if (C811140Vl7.LIZJ().LIZIZ != null) {
                    C811140Vl7.LIZJ().LIZIZ.dismissLoading();
                }
            }

            public static boolean LIZ(C817790Vvq c817790Vvq, WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.SecLinkLancet)) {
                    if (str != null) {
                        c817790Vvq.getClass();
                        if (JsBridgeManager.INSTANCE.canHandleUrl(str)) {
                            if (webView2 != null) {
                                JsBridgeManager.INSTANCE.delegateMessage(webView2, str);
                            }
                            return true;
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView2, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView2, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                if (str != null) {
                    c817790Vvq.getClass();
                    if (JsBridgeManager.INSTANCE.canHandleUrl(str)) {
                        if (webView2 != null) {
                            JsBridgeManager.INSTANCE.delegateMessage(webView2, str);
                        }
                        return true;
                    }
                }
                return super.shouldOverrideUrlLoading(webView2, str);
            }

            public static boolean LIZIZ(C817790Vvq c817790Vvq, WebView webView2, String str) {
                if (C0WN4.LIZIZ(webView2, HostLancetType.MultiPlatformLancet)) {
                    return LIZ(c817790Vvq, webView2, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView2, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c817790Vvq.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c817790Vvq.hashCode());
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
                return LIZ(c817790Vvq, webView2, str);
            }
        });
        JsBridgeManager.INSTANCE.registerJsBridgeWithWebView(this, this.LIZ);
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.openSms")
    private void openSms(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("phone_number") final String str, @BridgeParam("sms_content") final String str2) {
        C811140Vl7.LIZJ().LIZIZ(new Runnable() { // from class: X.0Vvs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.LIZ() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("smsto:");
                    sb.append(str);
                    Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(StringBuilderCache.release(sb)));
                    intent.putExtra("sms_body", str2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.c.LIZ(), intent);
                }
            }
        });
    }

    @BridgeMethod(privilege = "public", sync = "SYNC", value = "second_verify.close")
    private void close(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("status_code") final int i, @BridgeParam(defaultString = "", value = "message") final String str, @BridgeParam(defaultString = "", value = "verify_ticket") final String str2) {
        C811140Vl7.LIZJ().LIZIZ(new Runnable() { // from class: X.0VlC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (i == 0) {
                    InterfaceC303130Bng interfaceC303130Bng = C811140Vl7.LIZJ().LIZJ;
                    if (interfaceC303130Bng != null) {
                        interfaceC303130Bng.onSuccess(str2);
                    }
                } else {
                    InterfaceC303130Bng interfaceC303130Bng2 = C811140Vl7.LIZJ().LIZJ;
                    if (interfaceC303130Bng2 != null) {
                        interfaceC303130Bng2.onError(i, str);
                    }
                }
                Activity activityLIZ = this.d.LIZ();
                if (activityLIZ != null) {
                    activityLIZ.finish();
                }
            }
        });
    }

    @BridgeMethod(privilege = "public", sync = "ASYNC", value = "second_verify.fetch")
    private void fetch(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam(required = true, value = "url") final String str, @BridgeParam(defaultString = FetchV3Method.METHOD_GET, value = "method") final String str2, @BridgeParam("params") final String str3, @BridgeParam("data") final String str4) {
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0foA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (FetchV3Method.METHOD_GET.equals(str2)) {
                    try {
                        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
                        reqContext.addCommonParams = true;
                        String str5 = NetworkClient.getDefault().get(C025A.LIZ(str, new JSONObject(str3)).toString(), null, reqContext);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("response", new JSONObject(str5));
                        iBridgeContext.callback(BridgeResult.Companion.createSuccessResult(jSONObject));
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (th instanceof CommonHttpException) {
                                jSONObject2.put("status", th.getResponseCode());
                            }
                            iBridgeContext.callback(BridgeResult.Companion.createSuccessResult(jSONObject2));
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                }
                try {
                    new NetworkClient.ReqContext();
                    String strPost = NetworkClient.getDefault().post(C025A.LIZ(str, new JSONObject(str3)).toString(), C025A.LIZIZ(new JSONObject(str4)));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("response", strPost);
                    iBridgeContext.callback(BridgeResult.Companion.createSuccessResult(jSONObject3));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    try {
                        JSONObject jSONObject4 = new JSONObject();
                        if (th2 instanceof CommonHttpException) {
                            jSONObject4.put("status", th2.getResponseCode());
                        }
                        iBridgeContext.callback(BridgeResult.Companion.createSuccessResult(jSONObject4));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sd.ac.twice_verify.js.TwiceVerifyJSModule$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        });
    }
}
