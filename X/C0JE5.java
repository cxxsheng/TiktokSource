package X;

import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0JE5, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JE5 extends C0JHA {
    public String f;
    public BdpAppContext g;
    public View h;
    public C05HW i;
    public C493090JFg j;
    public WebView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public WebSettings f1618m;
    public String n = "";
    public boolean o;

    public abstract void W3();

    public void X3() {
    }

    public abstract String Y3();

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.mgl_i_slide_none, C496360JRv.LJIIJ());
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.k);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.destroy();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        WebSettings webSettings = this.f1618m;
        if (webSettings != null) {
            webSettings.setJavaScriptEnabled(false);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WebSettings webSettings = this.f1618m;
        if (webSettings != null) {
            webSettings.setAllowFileAccess(false);
            webSettings.setAllowContentAccess(false);
            webSettings.setJavaScriptEnabled(true);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.act.AbsH5Activity", "com_minigame_merge_miniapp_base_activity_AbsH5Activity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            finish();
            return;
        }
        WebView webView = this.k;
        if (webView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
            WebView webView2 = this.k;
            if (webView2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView2);
            return;
        }
        if (getSupportFragmentManager().popBackStackImmediate()) {
            return;
        }
        finish();
    }

    public final void startLoading() {
        View view = this.h;
        if (view != null) {
            view.setVisibility(4);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.setVisibility(4);
        }
        C05HW c05hw = this.i;
        if (c05hw != null) {
            c05hw.setVisibility(4);
        }
        this.o = false;
        C493090JFg c493090JFg = this.j;
        if (c493090JFg != null) {
            c493090JFg.setVisibility(0);
        }
        C493090JFg c493090JFg2 = this.j;
        if (c493090JFg2 != null) {
            c493090JFg2.a.LIZIZ();
        }
    }

    public final void init() throws JSONException {
        WebSettings settings;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(getWindow(), 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), Integer.MIN_VALUE);
        getWindow().setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(true);
        this.h = findViewById(R.id.btt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q56), new ACListenerS40S0100000_2(this, 28));
        View viewFindViewById = findViewById(R.id.awo);
        viewFindViewById.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 29));
        View viewFindViewById2 = findViewById(R.id.q2v);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.l = (FrameLayout) viewFindViewById2;
        WebView webView = new WebView(this);
        this.k = webView;
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            frameLayout.addView(webView, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        C493090JFg c493090JFg = new C493090JFg(this);
        this.j = c493090JFg;
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 != null) {
            frameLayout2.addView(c493090JFg, 1, new ViewGroup.LayoutParams(-1, -1));
        }
        C05HW c05hw = new C05HW(this);
        this.i = c05hw;
        FrameLayout frameLayout3 = this.l;
        if (frameLayout3 != null) {
            frameLayout3.addView(c05hw, 2, new ViewGroup.LayoutParams(-1, -1));
        }
        WebView webView2 = this.k;
        if (webView2 != null) {
            final BdpAppContext bdpAppContext = this.g;
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView2, new C0JS4(bdpAppContext) { // from class: X.0JRy
                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView3, String str) {
                    if (C0WN4.LIZIZ(webView3, HostLancetType.WebViewLancet)) {
                        return LIZJ(this, webView3, str);
                    }
                    if (LIZJ(this, webView3, str)) {
                        return true;
                    }
                    try {
                        return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView3, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.m.ba.act.AbsH5Activity$createWebViewClient$1", "com_minigame_merge_miniapp_base_activity_AbsH5Activity$createWebViewClient$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }

                public final boolean LIZ(WebView view, String url) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url, "url");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("url: ");
                    sb.append(url);
                    BdpLogger.i("tmg_AbsH5Activity", StringBuilderCache.release(sb));
                    if (!C495790JPq.LIZIZ(url) && !C0JTV.LIZIZ()) {
                        this.LIZIZ.a4(1, url);
                        return true;
                    }
                    this.LIZIZ.n = url;
                    return super.shouldOverrideUrlLoading(view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(handler, "handler");
                    Intrinsics.checkNotNullParameter(error, "error");
                    C0JE5 c0je5 = this.LIZIZ;
                    String url = error.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "error.url");
                    c0je5.Z3(url);
                }

                public static boolean LIZIZ(C496390JRy c496390JRy, WebView webView3, String str) {
                    if (C0WN4.LIZIZ(webView3, HostLancetType.SecLinkLancet)) {
                        return c496390JRy.LIZ(webView3, str);
                    }
                    if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                        System.nanoTime();
                        boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView3, str);
                        System.nanoTime();
                        if (zShouldOverrideUrlLoading) {
                            return true;
                        }
                    }
                    return c496390JRy.LIZ(webView3, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (request.isForMainFrame()) {
                        C0JE5 c0je5 = this.LIZIZ;
                        String string = request.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                        c0je5.Z3(string);
                    }
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
                    if (request.isForMainFrame()) {
                        C0JE5 c0je5 = this.LIZIZ;
                        String string = request.getUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
                        c0je5.Z3(string);
                    }
                }

                public static boolean LIZJ(C496390JRy c496390JRy, WebView webView3, String str) {
                    if (C0WN4.LIZIZ(webView3, HostLancetType.MultiPlatformLancet)) {
                        return LIZIZ(c496390JRy, webView3, str);
                    }
                    boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView3, str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c496390JRy.getClass().getCanonicalName());
                    sb.append("@");
                    sb.append(c496390JRy.hashCode());
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                    sb2.append(!zShouldOverrideUrlLoading);
                    sb2.append(" url: ");
                    sb2.append(str);
                    StringBuilderCache.release(sb2);
                    if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView3, str)) {
                        return true;
                    }
                    return LIZIZ(c496390JRy, webView3, str);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView view, int i, String description, String failingUrl) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(description, "description");
                    Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                    this.LIZIZ.Z3(failingUrl);
                }
            });
        }
        WebView webView3 = this.k;
        if (webView3 != null) {
            webView3.setWebChromeClient(new WebChromeClient() { // from class: X.0JE6
                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView view, int i) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onProgressChanged(view, i);
                    if (i == 0) {
                        this.LIZ.startLoading();
                        return;
                    }
                    if (i != 100) {
                        return;
                    }
                    C0JE5 c0je5 = this.LIZ;
                    if (c0je5.o) {
                        return;
                    }
                    View view2 = c0je5.h;
                    if (view2 != null) {
                        view2.setVisibility(4);
                    }
                    C05HW c05hw2 = c0je5.i;
                    if (c05hw2 != null) {
                        c05hw2.setVisibility(4);
                    }
                    C493090JFg c493090JFg2 = c0je5.j;
                    if (c493090JFg2 != null) {
                        c493090JFg2.setVisibility(4);
                    }
                    C493090JFg c493090JFg3 = c0je5.j;
                    if (c493090JFg3 != null) {
                        c493090JFg3.a.LIZJ();
                    }
                    WebView webView4 = c0je5.k;
                    if (webView4 == null) {
                        return;
                    }
                    webView4.setVisibility(0);
                }
            });
        }
        WebView webView4 = this.k;
        if (webView4 != null) {
            settings = webView4.getSettings();
        } else {
            settings = null;
        }
        this.f1618m = settings;
        if (settings != null) {
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setJavaScriptEnabled(true);
            settings.setTextZoom(100);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setCacheMode(2);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            if (this.k != null) {
                W3();
            }
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setLoadsImagesAutomatically(true);
            settings.setDefaultTextEncodingName("utf-8");
        }
        C05HW c05hw2 = this.i;
        if (c05hw2 != null) {
            c05hw2.setOnRetrySpanClickListener(new C05HY() { // from class: X.0JEA
                @Override // X.C05HY
                public final void onClick() {
                    this.LIZ.startLoading();
                    WebView webView5 = this.LIZ.k;
                    if (webView5 != null) {
                        webView5.reload();
                    }
                }
            });
        }
        startLoading();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("key_unique_id", this.f);
    }

    public final void Z3(String str) {
        if (this.k != null && TextUtils.equals(str, this.n)) {
            if (!NetUtil.isNetworkAvailable(this)) {
                a4(0, str);
            } else {
                a4(1, str);
            }
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2572);
        overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
        if (bundle == null) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("key_unique_id");
                this.f = stringExtra;
                this.g = AppContextManager.getAppContextByUniqueId(stringExtra);
            }
        } else {
            this.g = AppContextManager.getAppContextByUniqueId(bundle.getString("key_unique_id"));
        }
        init();
        X3();
        this.n = Y3();
        WebView webView = this.k;
        if (webView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, this.n);
        }
    }

    public final void a4(int i, String str) {
        View view = this.h;
        if (view != null) {
            view.setVisibility(0);
        }
        WebView webView = this.k;
        if (webView != null) {
            webView.setVisibility(4);
        }
        C493090JFg c493090JFg = this.j;
        if (c493090JFg != null) {
            c493090JFg.setVisibility(4);
        }
        C493090JFg c493090JFg2 = this.j;
        if (c493090JFg2 != null) {
            c493090JFg2.a.LIZJ();
        }
        C05HW c05hw = this.i;
        if (c05hw != null) {
            c05hw.setErrorCode(i);
        }
        C05HW c05hw2 = this.i;
        if (c05hw2 != null) {
            c05hw2.setVisibility(0);
        }
        this.o = true;
    }
}
