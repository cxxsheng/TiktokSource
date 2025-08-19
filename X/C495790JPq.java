package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.WindowInsets;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.media.BdpFileChooseHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.WebViewManager;
import com.minigame.merge.miniapp.util.VideoFullScreenHelper;
import com.minigame.merge.miniapphost.util.IllegalColorException;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.lang.ref.SoftReference;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0JPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495790JPq extends FrameLayout implements DownloadListener {
    public final int a;
    public String b;
    public Integer c;
    public InterfaceC495850JPw d;
    public C1CCA e;
    public final WebView f;
    public final C04AY g;
    public final C0JS1 h;
    public VideoFullScreenHelper i;
    public C495810JPs j;
    public final BdpAppContext k;

    public BdpFileChooseHandler getFileChooseHandler() {
        return null;
    }

    public BdpAppContext getMiniAppContext() {
        return this.k;
    }

    public WebView getWebView() {
        return this.f;
    }

    public int getWebViewId() {
        return this.a;
    }

    public static String getUnsafePageUrl() {
        return HostAppInfoUtil.getInstance().getHostString(1004, "https://lf3-mgsdk.dailygn.com/obj/minigame-developer-public/obj/unsupported.html");
    }

    public final void LIZJ() {
        Activity currentActivity = getMiniAppContext().getCurrentActivity();
        if (this.c != null && currentActivity != null && currentActivity.getWindow() != null) {
            currentActivity.getWindow().setSoftInputMode(this.c.intValue());
        }
    }

    public final void LIZLLL() {
        Activity currentActivity = getMiniAppContext().getCurrentActivity();
        if (currentActivity != null && currentActivity.getWindow() != null && currentActivity.getWindow().getAttributes() != null) {
            this.c = Integer.valueOf(currentActivity.getWindow().getAttributes().softInputMode);
            currentActivity.getWindow().setSoftInputMode(16);
        }
    }

    public static boolean LIZ(String str) {
        if (str != null) {
            if (str.startsWith(getUnsafePageUrl()) || str.startsWith("file:///android_asset/err-page.html")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("http://") || str.startsWith("https://")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        AppBrandLogger.d("tmg_NativeWebView", "dispatchTouchEvent ", Boolean.valueOf(zDispatchTouchEvent));
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (windowInsets != null) {
            setPadding(0, 0, 0, Math.max(0, windowInsets.getSystemWindowInsetBottom()));
            return windowInsets.consumeSystemWindowInsets();
        }
        return windowInsets;
    }

    public void setProgressBarColor(String str) {
        try {
            String strLJIJ = C496360JRv.LJIJ(str, this.b);
            if (!TextUtils.isEmpty(strLJIJ)) {
                this.b = strLJIJ;
                this.g.setProgressDrawable(new ClipDrawable(new ColorDrawable(C496360JRv.LJIILJJIL(strLJIJ)), 3, 1));
            }
        } catch (IllegalColorException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "sepro2barcol", "com/minigame/merge/miniapphost/util/IllegalColorException", ProfileManager.VERSION);
            AppBrandLogger.e("tmg_NativeWebView", e);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        AppBrandLogger.d("tmg_NativeWebView", "onTouchEvent ", Boolean.valueOf(zOnTouchEvent));
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "com_minigame_merge_miniapp_component_nativeview_NativeWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openWebBrowser(getContext(), str, true);
    }

    public C495790JPq(Context context, int i, C1CCA c1cca, InterfaceC495850JPw interfaceC495850JPw, C484670Iso c484670Iso) throws JSONException {
        super(context);
        this.b = "#51a0d8";
        this.a = i;
        WebView webView = new WebView(context);
        this.f = webView;
        webView.setDownloadListener(this);
        this.k = c484670Iso;
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        C04AY c04ay = new C04AY(context);
        this.g = c04ay;
        C0JS1 c0js1 = new C0JS1(this, c484670Iso);
        this.h = c0js1;
        getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(2.0f);
        addView(webView, new FrameLayout.LayoutParams(-1, -1));
        addView(c04ay, new FrameLayout.LayoutParams(-1, iLIZIZ));
        c04ay.setVisibility(8);
        setProgressBarColor(this.b);
        WebSettings settings = webView.getSettings();
        new C0JQ1(settings).LIZ();
        settings.setSupportZoom(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        WebView.setWebContentsDebuggingEnabled(C0JTV.LIZIZ());
        final BdpAppContext miniAppContext = getMiniAppContext();
        webView.setWebChromeClient(new C0JPO(this, miniAppContext) { // from class: X.0JS8
            public final void LIZ(final String str, final GeolocationPermissions.Callback callback) {
                AppBrandLogger.d("tmg_NativeWebViewChromeClient", "location permission ", str);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add("android.permission.ACCESS_COARSE_LOCATION");
                linkedHashSet.add("android.permission.ACCESS_FINE_LOCATION");
                ((AuthorizationService) this.LIZIZ.getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.loc.web"), linkedHashSet, new AbsPermitListener() { // from class: X.0JS9
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onGranted() {
                        AppBrandLogger.d("tmg_NativeWebViewChromeClient", "granted location");
                        GeolocationPermissions.Callback callback2 = callback;
                        String str2 = str;
                        if (!HeliosOptimize.shouldSkip(100012, callback2)) {
                            Object[] objArr = {str2, Boolean.TRUE, Boolean.FALSE};
                            if (!HeliosOptimize.shouldSkip(100012, callback2, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                                extraInfo.setHashTokenValue(2072806710);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback2, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        callback2.invoke(str2, true, false);
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public final void onDenied(List<PermitResult> list) {
                        AppBrandLogger.d("tmg_NativeWebViewChromeClient", "denied location");
                        GeolocationPermissions.Callback callback2 = callback;
                        String str2 = str;
                        if (!HeliosOptimize.shouldSkip(100012, callback2)) {
                            Boolean bool = Boolean.FALSE;
                            Object[] objArr = {str2, bool, bool};
                            if (!HeliosOptimize.shouldSkip(100012, callback2, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                                extraInfo.setHashTokenValue(-1131879771);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback2, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        callback2.invoke(str2, false, false);
                    }
                });
            }

            @Override // android.webkit.WebChromeClient
            public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
                Object[] objArr = {str, callback};
                if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
                    extraInfo.setHashTokenValue(948612390);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100003, "com/minigame/merge/miniapp/component/nativeview/NativeWebViewChromeClientFlavor", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    LIZ(str, callback);
                } else {
                    WebLancet.reportMonitor(str);
                    LIZ(str, callback);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, c0js1);
        webView.addJavascriptInterface(new Object(this) { // from class: X.0JPF
            public final SoftReference<C495790JPq> LIZ;

            {
                if (this != null) {
                    this.getWebViewId();
                    this.LIZ = new SoftReference<>(this);
                }
            }

            @JavascriptInterface
            public String invoke(String str) {
                AppBrandLogger.d("WebComponentBridge", "invoke native webView event---", str);
                SoftReference<C495790JPq> softReference = this.LIZ;
                if (softReference != null && softReference.get() != null) {
                    final C495790JPq c495790JPq = this.LIZ.get();
                    if ("reload".equals(str)) {
                        c495790JPq.getClass();
                        TimonTransmit.android_view_View_post(c495790JPq, new Runnable() { // from class: X.0JPp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                WebView webView2 = c495790JPq.f;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("document.location.replace('");
                                sb.append(c495790JPq.h.LIZJ);
                                sb.append("')");
                                webView2.evaluateJavascript(StringBuilderCache.release(sb), null);
                            }
                        });
                        return "";
                    }
                    return "";
                }
                return "";
            }

            @JavascriptInterface
            public String publish(String str, String str2, int[] iArr) {
                AppBrandLogger.d("WebComponentBridge", " publish event ", str, " param ", str2, " webviewIds ", iArr);
                SoftReference<C495790JPq> softReference = this.LIZ;
                if (softReference != null && softReference.get() != null) {
                    this.LIZ.get();
                    return null;
                }
                return null;
            }
        }, "ttJSCore");
        ((WebViewManager) c484670Iso.getService(WebViewManager.class)).addWebComponent(this);
        this.j = new C495810JPs(c484670Iso, webView, new C495860JPx(this));
        LIZLLL();
        this.e = c1cca;
        this.d = interfaceC495850JPw;
        c0js1.LIZIZ = new C495820JPt(this);
    }
}
