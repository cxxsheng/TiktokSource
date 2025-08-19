package X;

import Y.ACListenerS42S0100000_4;
import Y.ATListenerS653S0100000_49;
import Y.ATListenerS68S0110000_49;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.web.IRenderProcessGoneDetail;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView;
import com.ss.android.ugc.aweme.bottomsheet.titlebar.NormalWebTitleBar;
import com.ss.android.ugc.aweme.bottomsheet.titlebar.SimpleWebTitleBar;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EF8, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EF8 extends AbsBottomSheetView implements InterfaceC1567420qmX {
    public ContextProviderFactory A;
    public AbsDownloadStatusBarProvider B;
    public Map<String, Object> C;
    public RifleLoaderBuilder D;
    public final Lazy E;
    public boolean F;
    public Map<Integer, View> q;
    public IRifleContainerViewHandler r;
    public C08MJ s;

    /* renamed from: t, reason: collision with root package name */
    public List<AbstractC823250WBc> f4772t;
    public BulletWebViewClient u;
    public BulletWebChromeClient v;
    public BaseLynxClientDelegate w;
    public IBridgeMethodProvider x;
    public BaseUriLoadDelegate y;
    public IResourceLoadDepend z;

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final C1ED0 LIZJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final IBridgeMethodProvider getBridgeMethodProvider() {
        return this.x;
    }

    public final IRifleContainerViewHandler getContainerHandler() {
        return this.r;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.A;
    }

    public final AbsDownloadStatusBarProvider getDownloadStatusBarProvider() {
        return this.B;
    }

    public final IResourceLoadDepend getGeckoDepend() {
        return this.z;
    }

    public final BaseLynxClientDelegate getLynxClientDelegate() {
        return this.w;
    }

    public final Map<String, Object> getLynxGlobalPropsMap() {
        return this.C;
    }

    public final RifleLoaderBuilder getRifleLoaderBuilder() {
        return this.D;
    }

    @Override // X.InterfaceC1567420qmX
    public RifleLoaderBuilder getRifleLoaderBulider() {
        return this.D;
    }

    public final List<AbstractC823250WBc> getSimpleWebLoadListenerList() {
        return this.f4772t;
    }

    public final C08MJ getTitleBarListener() {
        return this.s;
    }

    public final BaseUriLoadDelegate getUriLoadDelegate() {
        return this.y;
    }

    public final BulletWebChromeClient getWebChromeClientDelegate() {
        return this.v;
    }

    public final BulletWebViewClient getWebViewClientDelegate() {
        return this.u;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final CoordinatorLayout.LayoutParams LJFF() {
        return new CoordinatorLayout.LayoutParams(-1, -1);
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView, X.InterfaceC1567440qmZ
    public final void dismiss() {
        super.dismiss();
        IRifleContainerViewHandler iRifleContainerViewHandler = this.r;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onViewDismiss();
        }
    }

    public final C823240WBb getWebLoadListener() {
        return (C823240WBb) this.E.getValue();
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IRifleContainerViewHandler iRifleContainerViewHandler = this.r;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.r = null;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView, X.InterfaceC1567440qmZ
    public final void show() {
        super.show();
        IRifleContainerViewHandler iRifleContainerViewHandler = this.r;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.onViewShow();
        }
    }

    @Override // X.InterfaceC1567420qmX
    public final void LIZ() {
        IRifleContainerHandler iRifleContainerHandlerLoad;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        String str = getParams().LIZIZ.LIZIZ;
        if (str != null) {
            IRifleContainerViewHandler iRifleContainerViewHandler2 = this.r;
            if (iRifleContainerViewHandler2 != null) {
                iRifleContainerViewHandler2.loadNewUrl(str);
            } else {
                RifleLoaderBuilder rifleLoaderBuilder = this.D;
                if (rifleLoaderBuilder != null && (iRifleContainerHandlerLoad = rifleLoaderBuilder.load()) != null) {
                    if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                        iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
                    } else {
                        iRifleContainerViewHandler = null;
                    }
                    this.r = iRifleContainerViewHandler;
                    Iterator<T> it = getBehaviorListenerList().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2282331EEy) it.next()).LIZ(5);
                    }
                }
            }
        }
        super.show();
        IRifleContainerViewHandler iRifleContainerViewHandler3 = this.r;
        if (iRifleContainerViewHandler3 != null) {
            iRifleContainerViewHandler3.onViewShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final void LJII() {
        if (C2282311EEw.LIZ(getContext()) == null) {
            return;
        }
        super.LJII();
        getStateChangeCallbackList().add(new AbstractC2281471EBq() { // from class: X.1ECc
            @Override // X.AbstractC2281471EBq
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC2281471EBq
            public final void LIZIZ(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }
        });
        List<InterfaceC2282331EEy> behaviorListenerList = getBehaviorListenerList();
        C823240WBb webLoadListener = getWebLoadListener();
        webLoadListener.getClass();
        behaviorListenerList.add(new C1EFP(webLoadListener));
        getWebLoadListener().e = new AbstractC823250WBc() { // from class: X.0WBe
            @Override // X.AbstractC823250WBc
            public final void LIZIZ(int i, IWebKitViewService iWebKitViewService) {
                if (i != 1) {
                    if (i == 3) {
                        this.LIZ.LJIIJJI(R.id.orl).setVisibility(0);
                    }
                } else {
                    this.LIZ.LJIIJJI(R.id.orl).setVisibility(8);
                    this.LIZ.LJIIJJI(R.id.jnr).setVisibility(8);
                }
                Iterator<T> it = this.LIZ.getSimpleWebLoadListenerList().iterator();
                while (it.hasNext()) {
                    ((AbstractC823250WBc) it.next()).LIZIZ(i, iWebKitViewService);
                }
            }
        };
        ATListenerS68S0110000_49 aTListenerS68S0110000_49 = new ATListenerS68S0110000_49(this, 2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJIIJJI(R.id.sak), aTListenerS68S0110000_49);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LJIIJJI(R.id.ycw), aTListenerS68S0110000_49);
        List<AbstractC823250WBc> list = this.f4772t;
        NormalWebTitleBar normalWebTitleBar = (NormalWebTitleBar) LJIIJJI(R.id.sak);
        normalWebTitleBar.getClass();
        list.add(new C2220431Boc(normalWebTitleBar));
        List<InterfaceC2282331EEy> behaviorListenerList2 = getBehaviorListenerList();
        NormalWebTitleBar normalWebTitleBar2 = (NormalWebTitleBar) LJIIJJI(R.id.sak);
        normalWebTitleBar2.getClass();
        behaviorListenerList2.add(new C1EFK(normalWebTitleBar2));
        ((SimpleWebTitleBar) LJIIJJI(R.id.ycw)).setTitleBarListener(this.s);
        ((NormalWebTitleBar) LJIIJJI(R.id.sak)).setTitleBarListener(new C08MJ() { // from class: X.08NL
            @Override // X.C08MJ
            public final void onClick(int i) {
                if (i == 3) {
                    this.LIZ.dismiss();
                }
                C08MJ titleBarListener = this.LIZ.getTitleBarListener();
                if (titleBarListener != null) {
                    titleBarListener.onClick(i);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIJJI(R.id.ydm), new ACListenerS42S0100000_4(this, 161));
        C1362860lSb.LIZJ(LJIIJJI(R.id.ork));
        C1362860lSb.LIZJ(LJIIJJI(R.id.r37));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIJJI(R.id.ork), new ACListenerS42S0100000_4(this, 159));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIIJJI(R.id.r37), new ACListenerS42S0100000_4(this, BalanceExecutionNormalLow.ID));
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final void LJIIIIZZ() {
        RifleLoaderBuilder rifleLoaderBuilderWith;
        super.LJIIIIZZ();
        String str = getParams().LIZIZ.LIZIZ;
        if (str != null) {
            Bundle bundle = getBundle();
            final Context context = getContext();
            if (context == null) {
                rifleLoaderBuilderWith = null;
            } else {
                rifleLoaderBuilderWith = Rifle.Companion.with(str, new ContainerViewStrategy() { // from class: X.1EFG
                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final boolean useCache() {
                        return true;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return context;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup.LayoutParams getLayoutParams() {
                        return new FrameLayout.LayoutParams(-1, -1);
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup getContainerView() {
                        return (ViewGroup) this.LJIIJJI(R.id._4_o_res_0x7f0aca75);
                    }
                });
                AbsDownloadStatusBarProvider absDownloadStatusBarProvider = this.B;
                if (absDownloadStatusBarProvider == null) {
                    absDownloadStatusBarProvider = new AbsDownloadStatusBarProvider() { // from class: X.1EF6
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                        public final String getClickTag() {
                            return "";
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                        public final ViewGroup getStatusBarContainer() {
                            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getRootView(), R.id._18_res_0x7f0a04bb);
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
                        public final TextView getStatusBarTextView() {
                            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getRootView(), R.id._17_res_0x7f0a04ba);
                        }
                    };
                }
                rifleLoaderBuilderWith.LJJ = absDownloadStatusBarProvider;
                rifleLoaderBuilderWith.bridgeMethodProvider(this.x);
                rifleLoaderBuilderWith.uriLoadDelegate(this.y);
                ContextProviderFactory contextProviderFactory = this.A;
                if (contextProviderFactory == null) {
                    rifleLoaderBuilderWith.getClass();
                } else {
                    rifleLoaderBuilderWith.LJ = contextProviderFactory;
                }
                rifleLoaderBuilderWith.lynxGlobalPropsMap(this.C);
                rifleLoaderBuilderWith.LJIIZILJ = new IOverScrollListener() { // from class: X.1EFE
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener
                    public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
                        boolean z2;
                        boolean z3 = true;
                        if (i6 > 0) {
                            C1ED0 behavior = this.a.getBehavior();
                            if (i2 > 0 || i4 > 0) {
                                z3 = false;
                            }
                            behavior.LLJLLIL(z3);
                            return;
                        }
                        if (i6 != 0 || i4 != 0) {
                            return;
                        }
                        C1EF8 c1ef8 = this.a;
                        if (!c1ef8.F) {
                            return;
                        }
                        if (i2 < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1ef8.F = z2;
                        if (!z2) {
                            return;
                        }
                        C1ED0 behavior2 = c1ef8.getBehavior();
                        if (i2 >= 0) {
                            z3 = false;
                        }
                        behavior2.LLJLLIL(z3);
                    }
                };
                rifleLoaderBuilderWith.LJFF = new BulletWebViewClient() { // from class: X.0W83
                    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
                    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                        this.a = iWebKitViewService;
                        this.b.getWebLoadListener().a = iWebKitViewService;
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.LIZIZ(iWebKitViewService);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onLoadResource(WebView webView, String str2) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onLoadResource(webView, str2);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final boolean onRenderProcessGone(WebView webView, IRenderProcessGoneDetail iRenderProcessGoneDetail) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            return webViewClientDelegate.onRenderProcessGone(webView, iRenderProcessGoneDetail);
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            return webViewClientDelegate.shouldInterceptRequest(webView, iWebResourceRequest);
                        }
                        return null;
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            return webViewClientDelegate.shouldOverrideUrlLoading(webView, iWebResourceRequest);
                        }
                        return false;
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageFinished(WebView webView, String str2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(this.b.getWebLoadListener(), webView, str2);
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(webViewClientDelegate, webView, str2);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                            return LIZJ(this, webView, str2);
                        }
                        if (LIZJ(this, webView, str2)) {
                            return true;
                        }
                        try {
                            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bot2.sheetview.WebBottomSheetPageView$createWebViewClientDelegate$1", "com_ss_android_ugc_aweme_bottomsheet_sheetview_WebBottomSheetPageView$createWebViewClientDelegate$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        if (!NetWorkMonitorGlobalConfig.isReady()) {
                            BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                            if (webViewClientDelegate == null) {
                                return null;
                            }
                            return webViewClientDelegate.shouldInterceptRequest(webView, str2);
                        }
                        InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str2, null, webView, null, null, InterceptActionEnum.CONTINUE));
                        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                            return interceptContextOnShouldInterceptRequestUrl.getResponse();
                        }
                        if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                            throw interceptContextOnShouldInterceptRequestUrl.getException();
                        }
                        WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                        String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                        BulletWebViewClient webViewClientDelegate2 = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate2 == null) {
                            return null;
                        }
                        return webViewClientDelegate2.shouldInterceptRequest(webView2, request);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(this.b.getWebLoadListener(), webView, str2, bitmap);
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(webViewClientDelegate, webView, str2, bitmap);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
                        this.b.getWebLoadListener().onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        this.b.getWebLoadListener().getClass();
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onReceivedSslError(webView, sslErrorHandler, sslError);
                        }
                    }

                    public static boolean LIZJ(C0W83 c0w83, WebView webView, String str2) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                            BulletWebViewClient webViewClientDelegate = c0w83.b.getWebViewClientDelegate();
                            if (webViewClientDelegate == null) {
                                return false;
                            }
                            return webViewClientDelegate.shouldOverrideUrlLoading(webView, str2);
                        }
                        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c0w83.getClass().getCanonicalName());
                        sb.append("@");
                        sb.append(c0w83.hashCode());
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                        sb2.append(!zShouldOverrideUrlLoading);
                        sb2.append(" url: ");
                        sb2.append(str2);
                        StringBuilderCache.release(sb2);
                        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str2)) {
                            return true;
                        }
                        BulletWebViewClient webViewClientDelegate2 = c0w83.b.getWebViewClientDelegate();
                        if (webViewClientDelegate2 == null) {
                            return false;
                        }
                        return webViewClientDelegate2.shouldOverrideUrlLoading(webView, str2);
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str2, String str3) {
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onReceivedHttpAuthRequest(webView, httpAuthHandler, str2, str3);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onReceivedError(WebView webView, int i, String str2, String str3) {
                        this.b.getWebLoadListener().onReceivedError(webView, i, str2, str3);
                        BulletWebViewClient webViewClientDelegate = this.b.getWebViewClientDelegate();
                        if (webViewClientDelegate != null) {
                            webViewClientDelegate.onReceivedError(webView, i, str2, str3);
                        }
                    }
                };
                rifleLoaderBuilderWith.LJI = this.v;
                rifleLoaderBuilderWith.LJIJI = new ATListenerS653S0100000_49(this, 8);
                rifleLoaderBuilderWith.resourceLoaderDepend(this.z);
                rifleLoaderBuilderWith.LJJIFFI = new BaseLynxInnerViewScrollListener() { // from class: X.1EFC
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
                    public final String getInnerViewName() {
                        return "lynx-landing-page-scroll-view-container";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
                    public final void onScrollChanged(int i, int i2, int i3, int i4, float f, float f2) {
                        boolean z;
                        C1ED0 behavior = this.LIZ.getBehavior();
                        if (i2 <= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        behavior.LLJLLIL(z);
                    }
                };
                rifleLoaderBuilderWith.LJJI = new ILynxInnerViewTouchListener() { // from class: X.1EFN
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener
                    public final String getInnerViewName() {
                        return "lynx-landing-page-scroll-view-container";
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener
                    public final View.OnTouchListener getTouchListener() {
                        return new View.OnTouchListener() { // from class: X.1EFS
                            @Override // android.view.View.OnTouchListener
                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                return false;
                            }
                        };
                    }
                };
                rifleLoaderBuilderWith.lynxClientDelegate(this.w);
                rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
                rifleLoaderBuilderWith.LJJIJIL = true;
                rifleLoaderBuilderWith.params(bundle);
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null) {
                    iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                }
            }
            this.D = rifleLoaderBuilderWith;
        }
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final void LJIIIZ() {
        super.LJIIIZ();
        LJIIJJI(R.id.sak).setVisibility(8);
        LJIIJJI(R.id.ycw).setVisibility(8);
        ((ImageView) LJIIJJI(R.id.ydm)).setVisibility(8);
        int i = getParams().LIZ.LJ;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    LJIIJJI(R.id.sak).setVisibility(0);
                    ((NormalWebTitleBar) LJIIJJI(R.id.sak)).setTitle(getBundle().getString("bundle_web_title"));
                } else {
                    ((ImageView) LJIIJJI(R.id.ydm)).setVisibility(0);
                }
            } else {
                LJIIJJI(R.id.ycw).setVisibility(0);
            }
        }
        int i2 = getParams().LIZ.LJ;
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 != 4) {
                    LJIIL(LJIIJJI(R.id.sak).getLayoutParams().height);
                    return;
                } else {
                    LJIIL(0);
                    return;
                }
            }
            LJIIL(LJIIJJI(R.id.ycw).getLayoutParams().height);
        }
    }

    public final void setBridgeMethodProvider(IBridgeMethodProvider iBridgeMethodProvider) {
        this.x = iBridgeMethodProvider;
    }

    public final void setContainerHandler(IRifleContainerViewHandler iRifleContainerViewHandler) {
        this.r = iRifleContainerViewHandler;
    }

    public final void setContextProviderFactory(ContextProviderFactory contextProviderFactory) {
        this.A = contextProviderFactory;
    }

    public final void setDownloadStatusBarProvider(AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
        this.B = absDownloadStatusBarProvider;
    }

    public final void setGeckoDepend(IResourceLoadDepend iResourceLoadDepend) {
        this.z = iResourceLoadDepend;
    }

    public final void setLynxClientDelegate(BaseLynxClientDelegate baseLynxClientDelegate) {
        this.w = baseLynxClientDelegate;
    }

    public final void setRifleLoaderBuilder(RifleLoaderBuilder rifleLoaderBuilder) {
        this.D = rifleLoaderBuilder;
    }

    public final void setTitleBarListener(C08MJ c08mj) {
        this.s = c08mj;
    }

    public final void setUriLoadDelegate(BaseUriLoadDelegate baseUriLoadDelegate) {
        this.y = baseUriLoadDelegate;
    }

    public final void setWebChromeClientDelegate(BulletWebChromeClient bulletWebChromeClient) {
        this.v = bulletWebChromeClient;
    }

    public final void setWebViewClientDelegate(BulletWebViewClient bulletWebViewClient) {
        this.u = bulletWebViewClient;
    }

    public final void setLynxGlobalPropsMap(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.C = map;
    }

    public final void setSimpleWebLoadListenerList(List<AbstractC823250WBc> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f4772t = list;
    }

    @Override // X.InterfaceC1567420qmX
    public final void LIZIZ(int i) {
        getParams().LIZ.LIZLLL = i;
        LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final C2282291EEu LIZLLL(C1ED0 behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return new C2282291EEu(behavior);
    }

    public final void LJIIL(final int i) {
        TimonTransmit.android_view_View_post(LJIIJJI(R.id.b_1), new Runnable() { // from class: X.0WH9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup.LayoutParams layoutParams = this.a.LJIIJJI(R.id._4_o_res_0x7f0aca75).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
                this.a.LJIIJJI(R.id._4_o_res_0x7f0aca75).requestLayout();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EF8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = new LinkedHashMap();
        this.f4772t = new ArrayList();
        this.C = new LinkedHashMap();
        this.E = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS347S0000000_49.get$arr$(76));
        this.F = true;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView
    public final View LJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1EFU inflateViewPreloadService = getInflateViewPreloadService();
        if (inflateViewPreloadService != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZ = inflateViewPreloadService.LIZ(context);
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d44f0, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public final View LJIIJJI(int i) {
        if (this.q == null) {
            this.q = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.q.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.q.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.bottomsheet.sheetview.AbsBottomSheetView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bot2.sheetview.WebBottomSheetPageView", "com_ss_android_ugc_aweme_bottomsheet_sheetview_WebBottomSheetPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
