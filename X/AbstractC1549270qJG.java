package X;

import Y.ACListenerS39S0200000_26;
import Y.ACListenerS63S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.view.TitleBarConfig;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.business.WalletBusiness;
import com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar;
import com.ss.android.ugc.aweme.commercialize.views.OpenURLHintLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLandingPageOptimizeSecond;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qJG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1549270qJG implements IBaseBulletRootContainer {
    public boolean A;
    public List<String> B;
    public long C;
    public String D;
    public String E;
    public BulletWebViewClient F;
    public BulletWebChromeClient G;
    public C1549290qJI H;
    public AdVisibleAreaChangeMonitor I;

    /* renamed from: J, reason: collision with root package name */
    public long f3419J;
    public boolean K;
    public boolean L;
    public Integer M;
    public Integer N;

    /* renamed from: O, reason: collision with root package name */
    public Integer f3420O;
    public String P;
    public final C1549360qJP Q;
    public Runnable R;
    public ILynxClientDelegate S;
    public final ContextProviderFactory a;
    public final IBulletBusiness b;
    public View c;
    public BulletCommonTitleBar d;
    public View e;
    public Space f;
    public String g;
    public String h;
    public String i;
    public OpenURLHintLayout j;
    public SSWebView k;
    public IKitViewService l;

    /* renamed from: m, reason: collision with root package name */
    public ISchemaData f3421m;
    public BDXContainerModel n;
    public BDXPageModel o;
    public C1548470qHy p;
    public C1548520qI3 q;
    public AdExtraParamsBundle r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f3422t;
    public DmtStatusView u;
    public TextTitleBar v;
    public DmtStatusView w;
    public C1553510qQ6 x;
    public ACListenerS39S0200000_26 y;
    public Activity z;

    public int LJII() {
        return R.layout.__res_0x7f0d07c0;
    }

    public void LJIIJJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public void LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public abstract void LJIILLIIL(C1548470qHy c1548470qHy);

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final IBulletBusiness getBulletBusiness() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final IBulletActivityDelegate provideActivityDelegate() {
        return new C1549280qJH(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer
    public final BulletWebChromeClient provideWebChromeClientDelegate() {
        return new BulletWebChromeClient() { // from class: X.0qGi
            public View a;

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                BooleanParam hideNavBar;
                IntegerParam titleBarStyle;
                Integer value;
                ViewGroup viewGroup;
                View view = this.b.c;
                if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.csc)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a);
                }
                this.a = null;
                AbstractC1549270qJG abstractC1549270qJG = this.b;
                C1548470qHy c1548470qHy = abstractC1549270qJG.p;
                if (c1548470qHy != null) {
                    BooleanParam booleanParam = c1548470qHy.LJJJJ;
                    if (booleanParam != null) {
                        if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                            BDXPageModel bDXPageModel = abstractC1549270qJG.o;
                            if (bDXPageModel != null && (titleBarStyle = bDXPageModel.getTitleBarStyle()) != null && (value = titleBarStyle.getValue()) != null && value.intValue() == 1) {
                                abstractC1549270qJG.LJFF();
                                return;
                            }
                            BDXPageModel bDXPageModel2 = abstractC1549270qJG.o;
                            if (bDXPageModel2 != null && (hideNavBar = bDXPageModel2.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
                                return;
                            }
                            UIUtils.setViewVisibility(abstractC1549270qJG.d, 0);
                            UIUtils.setViewVisibility(abstractC1549270qJG.f, 0);
                            return;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("useOrdinaryWeb");
                    }
                }
                abstractC1549270qJG.LJ();
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient
            public final void setWebKitViewService(IWebKitViewService iWebKitViewService) {
                super.setWebKitViewService(iWebKitViewService);
                BulletWebChromeClient bulletWebChromeClient = this.b.G;
                if (bulletWebChromeClient != null) {
                    bulletWebChromeClient.setWebKitViewService(iWebKitViewService);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i) {
                BulletWebChromeClient bulletWebChromeClient = this.b.G;
                if (bulletWebChromeClient != null) {
                    bulletWebChromeClient.onProgressChanged(webView, i);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView webView, String str) {
                String str2;
                String value;
                C1548470qHy c1548470qHy;
                BulletCommonTitleBar bulletCommonTitleBar;
                StringParam title;
                AbstractC1549270qJG abstractC1549270qJG = this.b;
                abstractC1549270qJG.getClass();
                if (str != null) {
                    str.toString();
                    str2 = str;
                } else {
                    str2 = "";
                }
                BooleanParam booleanParam = null;
                if (!StringsKt__StringsJVMKt.startsWith$default(str2, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "https", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "about:", false, 2, null)) {
                    BDXPageModel bDXPageModel = abstractC1549270qJG.o;
                    if (bDXPageModel != null && (title = bDXPageModel.getTitle()) != null) {
                        value = title.getValue();
                    } else {
                        value = null;
                    }
                    if (TextUtils.isEmpty(value) && (c1548470qHy = abstractC1549270qJG.p) != null) {
                        BooleanParam booleanParam2 = c1548470qHy.LJJIJLIJ;
                        if (booleanParam2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("useReceivedTitle");
                        } else {
                            booleanParam = booleanParam2;
                        }
                        Boolean value2 = booleanParam.getValue();
                        if (value2 != null && value2.booleanValue() && !TextUtils.isEmpty(str) && !SearchLandingPageOptimizeSecond.LIZ() && (bulletCommonTitleBar = abstractC1549270qJG.d) != null) {
                            Intrinsics.checkNotNull(str);
                            bulletCommonTitleBar.setTitle((CharSequence) str);
                        }
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                ViewGroup viewGroup;
                this.a = view;
                ViewParent parent = null;
                if (view != null && view.getParent() != null) {
                    View view2 = this.a;
                    if (view2 != null) {
                        parent = view2.getParent();
                    }
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
                }
                View view3 = this.b.c;
                if (view3 != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.csc)) != null) {
                    viewGroup.addView(this.a);
                }
                AbstractC1549270qJG abstractC1549270qJG = this.b;
                UIUtils.setViewVisibility(abstractC1549270qJG.d, 8);
                UIUtils.setViewVisibility(abstractC1549270qJG.f, 8);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer
    public final BulletWebViewClient provideWebViewClientDelegate() {
        return new BulletWebViewClient() { // from class: X.0prL
            @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
            public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                this.a = iWebKitViewService;
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    bulletWebViewClient.LIZIZ(iWebKitViewService);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                boolean zAreEqual;
                SSWebView sSWebView;
                BooleanParam showCloseall;
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageFinished(bulletWebViewClient, webView, str);
                }
                AbstractC1549270qJG abstractC1549270qJG = this.b;
                abstractC1549270qJG.getClass();
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    interfaceC1549190qJ8LIZ.LJJJJLI(abstractC1549270qJG, true);
                }
                if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual("about:blank", str)) {
                    BDXPageModel bDXPageModel = abstractC1549270qJG.o;
                    if (bDXPageModel != null && (showCloseall = bDXPageModel.getShowCloseall()) != null) {
                        zAreEqual = Intrinsics.areEqual(showCloseall.getValue(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual || ((sSWebView = abstractC1549270qJG.k) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView))) {
                        BulletCommonTitleBar bulletCommonTitleBar = abstractC1549270qJG.d;
                        if (bulletCommonTitleBar != null) {
                            ((ImageView) bulletCommonTitleBar.LIZ(R.id.dw1)).setVisibility(0);
                            return;
                        }
                        return;
                    }
                    BulletCommonTitleBar bulletCommonTitleBar2 = abstractC1549270qJG.d;
                    if (bulletCommonTitleBar2 == null) {
                        return;
                    }
                    ((ImageView) bulletCommonTitleBar2.LIZ(R.id.dw1)).setVisibility(8);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    bulletWebViewClient.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    bulletWebViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebViewClientLancet_onPageStarted(bulletWebViewClient, webView, str, bitmap);
                }
                AbstractC1549270qJG abstractC1549270qJG = this.b;
                abstractC1549270qJG.getClass();
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    interfaceC1549190qJ8LIZ.LJJJJLI(abstractC1549270qJG, false);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    bulletWebViewClient.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                BulletWebViewClient bulletWebViewClient = this.b.F;
                if (bulletWebViewClient != null) {
                    bulletWebViewClient.onReceivedError(webView, i, str, str2);
                }
            }
        };
    }

    public boolean LIZLLL() {
        String strLJ;
        LJIIZILJ();
        C1548470qHy c1548470qHy = this.p;
        if (c1548470qHy != null) {
            strLJ = c1548470qHy.LJ();
        } else {
            strLJ = null;
        }
        return !TextUtils.isEmpty(strLJ);
    }

    public final BulletContainerView LJI() {
        Object objCreateFailure;
        Object obj = null;
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(provideBulletContainer(), 0);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof BulletContainerView)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
            objCreateFailure = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.ba.bas66", "gbulcon4v", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (BulletContainerView) obj;
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final ViewGroup provideBulletContainer() {
        if (this.c == null) {
            Logger.throwException(new IllegalArgumentException("root view is null"));
        }
        View view = this.c;
        Intrinsics.checkNotNull(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.csc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void LJ() {
        this.E = ProfileManager.VERSION;
        UIUtils.setViewVisibility(this.f, 8);
        UIUtils.setViewVisibility(this.e, 8);
        BulletCommonTitleBar bulletCommonTitleBar = this.d;
        if (bulletCommonTitleBar != null) {
            bulletCommonTitleBar.setBackgroundColor(0);
            bulletCommonTitleBar.LIZ(R.id.j8b).setVisibility(8);
            bulletCommonTitleBar.LIZ(R.id.title).setVisibility(8);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.dxf)).setImageResource(R.drawable.__res_0x7f080e82);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.dw1)).setImageResource(R.drawable.__res_0x7f080e88);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.blb)).setImageResource(R.drawable.__res_0x7f080e94);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.v23)).setImageResource(R.drawable.__res_0x7f080e8e);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.v_2)).setImageResource(R.drawable.__res_0x7f080e8a);
        }
    }

    public void LJFF() {
        this.E = ProfileManager.VERSION;
        UIUtils.setViewVisibility(this.f, 8);
        UIUtils.setViewVisibility(this.e, 0);
        UIUtils.setViewVisibility(this.d, 0);
        BulletCommonTitleBar bulletCommonTitleBar = this.d;
        if (bulletCommonTitleBar != null) {
            bulletCommonTitleBar.setBackgroundColor(0);
            bulletCommonTitleBar.LIZ(R.id.j8b).setVisibility(8);
            bulletCommonTitleBar.LIZ(R.id.title).setVisibility(0);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.blb)).setImageResource(R.drawable.__res_0x7f080e95);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.dxf)).setImageResource(R.drawable.__res_0x7f080e83);
            ((AppCompatImageView) bulletCommonTitleBar.LIZ(R.id.v23)).setImageResource(R.drawable.__res_0x7f080e8f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar r2 = r5.d
            if (r2 == 0) goto Lb
            com.bytedance.ies.bullet.service.schema.model.BDXPageModel r1 = r5.o
            com.bytedance.ies.bullet.service.schema.ISchemaData r0 = r5.f3421m
            r2.LIZLLL(r1, r0)
        Lb:
            com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar r1 = r5.d
            if (r1 == 0) goto L17
            X.0qQ5 r0 = new X.0qQ5
            r0.<init>()
            r1.setTitleWrap(r0)
        L17:
            X.0qHy r0 = r5.p
            r4 = 0
            java.lang.String r3 = "navBarStatusPadding"
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L42
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LJJIJIIJIL
            if (r0 != 0) goto L28
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r4
        L28:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L42
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L42
        L36:
            com.ss.android.ugc.aweme.commercialize.views.OpenURLHintLayout r1 = r5.j
            if (r1 == 0) goto L41
            int r0 = com.ss.android.ugc.aweme.utils.StatusBarUtil.getStatusBarHeight()
            r1.setPadding(r2, r0, r2, r2)
        L41:
            return
        L42:
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r0 = r5.r
            if (r0 == 0) goto L41
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LJIJJLI
            if (r0 != 0) goto L5c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L4d:
            java.lang.Object r0 = r4.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L41
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L41
            goto L36
        L5c:
            r4 = r0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1549270qJG.LJIIIZ():void");
    }

    public void LJIIZILJ() {
        IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin;
        IAppLogDepend iAppLogDepend;
        C1548470qHy c1548470qHy = this.p;
        if (c1548470qHy != null) {
            BooleanParam booleanParam = c1548470qHy.LJJIJ;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fromNotification");
                booleanParam = null;
            }
            Boolean value = booleanParam.getValue();
            if (value != null && value.booleanValue() && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV1(AppContextManager.INSTANCE.getApplicationContext(), "open_url", "umeng", "push", "0", 0L, new JSONObject());
            }
            if (StringsKt__StringsJVMKt.endsWith$default(c1548470qHy.LJ(), "pay", false, 2, null) && this.b.get(WalletBusiness.class) != null && (iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false)) != null) {
                iWalletServiceCreateIWalletServicebyMonsterPlugin.syncWallet();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[PHI: r3
      0x008f: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v3 java.lang.String) binds: [B:42:0x00b2, B:34:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0qJT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL() {
        /*
            r9 = this;
            boolean r0 = r9.K
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L17
            r9.K = r4
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r0 = r9.b
            com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge r1 = r0.getWebJsBridge()
            if (r1 == 0) goto L16
            java.lang.String r0 = "onCloseWebview"
            r1.sendJsEvent(r0, r2)
        L16:
            return r3
        L17:
            com.ss.android.ugc.aweme.zhima.IBulletBusiness r1 = r9.b
            java.lang.Class<com.ss.android.ugc.aweme.bullet.business.FeedbackBusiness> r0 = com.ss.android.ugc.aweme.bullet.business.FeedbackBusiness.class
            java.lang.Object r8 = r1.get(r0)
            com.bytedance.ies.bullet.service.schema.ISchemaData r5 = r9.f3421m
            if (r5 == 0) goto Lb5
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r2 = new com.bytedance.ies.bullet.service.sdk.param.IntegerParam
            java.lang.String r1 = "lp_dislike_seconds"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.<init>(r5, r1, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb5
            int r0 = r0.intValue()
        L3a:
            int r7 = r0 * 1000
            com.bytedance.ies.bullet.service.schema.ISchemaData r5 = r9.f3421m
            if (r5 == 0) goto Lb7
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            java.lang.String r1 = "lp_dislike"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r5, r1, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lb7
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb7
            long r5 = java.lang.System.currentTimeMillis()
            long r0 = r9.f3419J
            long r5 = r5 - r0
            long r1 = (long) r7
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb7
            if (r7 <= 0) goto Lb7
            boolean r0 = r9.L
            if (r0 != 0) goto Lb7
            if (r8 == 0) goto Lb7
            X.0qJe r0 = X.C1033090csi.LIZ
            X.0qJ8 r0 = r0.LIZ()
            boolean r0 = r0.LJIIIIZZ()
            if (r0 != r3) goto Lb7
            com.ss.android.ugc.aweme.bullet.views.BulletCommonTitleBar r0 = r9.d
            if (r0 == 0) goto Lb7
            X.06Ut r0 = r0.getTitleWrap()
            if (r0 == 0) goto Lb7
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r0 = r9.r
            if (r0 == 0) goto Laa
            java.lang.String r3 = r0.LIZJ()
            int r0 = r3.length()
            if (r0 <= 0) goto Laa
        L8f:
            int r0 = r3.length()
            if (r0 <= 0) goto Lb7
            android.app.Activity r2 = r9.z
            X.0qJT r1 = new X.0qJT
            r1.<init>()
            r8.getClass()
            X.0qJe r0 = X.C1033090csi.LIZ
            X.0qJ8 r0 = r0.LIZ()
            boolean r0 = r0.LJJI(r2, r3, r1)
            return r0
        Laa:
            com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle r0 = r9.r
            if (r0 == 0) goto Lb7
            java.lang.String r3 = r0.LIZIZ()
            if (r3 == 0) goto Lb7
            goto L8f
        Lb5:
            r0 = 0
            goto L3a
        Lb7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1549270qJG.LJIILL():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013d A[EDGE_INSN: B:83:0x013d->B:72:0x013d BREAK  A[LOOP:1: B:40:0x00ab->B:64:0x010f]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1549270qJG.LJIIIIZZ():void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.S = iLynxClientDelegate;
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public ContextProviderFactory provideContextProviderFactory(Context context) {
        return IBaseBulletRootContainer.DefaultImpls.provideContextProviderFactory(this, context);
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer
    public final void setOutWebViewChromeClientDelegate(BulletWebChromeClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.G = client;
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer
    public final void setTitleBarStatus(TitleBarConfig titleBarConfig) {
        BulletCommonTitleBar bulletCommonTitleBar = this.d;
        if (bulletCommonTitleBar != null) {
            bulletCommonTitleBar.setTitleBarStatus(titleBarConfig);
        }
    }

    @Subscribe
    public final void onJsBroadcast(C1549550qJi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1549290qJI c1549290qJI = this.H;
        if (c1549290qJI != null) {
            c1549290qJI.LIZ(event);
        }
    }

    public void LJIILIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJJJJLL(this);
        }
    }

    public void LJIILJJIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJIIL(this, this.k);
        }
    }

    public final void LJIIJ(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        String[] strArr = new String[2];
        strArr[0] = "platform = ";
        if (this.p != null) {
            str2 = "webview";
        } else {
            str2 = "unknown";
        }
        strArr[1] = str2;
        StringsKt.append(sb, strArr);
        StringsKt.append(sb, "status = ", str);
        StringsKt.append(sb, "url = ", this.s);
        AdALogHelper.LIZIZ("bullet_container", sb.toString());
    }

    @Subscribe
    public final void onEvent(C813820VpR c813820VpR) {
        InterfaceC895170YxM contextProviderFactory;
        Object objProvideInstance;
        SSWebView sSWebView;
        ContextProviderFactory contextProviderFactory2;
        IKitViewService iKitViewService = this.l;
        KitType kitType = null;
        if (iKitViewService != null) {
            contextProviderFactory = iKitViewService.getContextProviderFactory();
        } else {
            contextProviderFactory = null;
        }
        if ((contextProviderFactory instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory) != null) {
            objProvideInstance = contextProviderFactory2.provideInstance(IBulletContainer.class);
        } else {
            objProvideInstance = null;
        }
        IKitViewService iKitViewService2 = this.l;
        if (iKitViewService2 != null) {
            kitType = iKitViewService2.getKitType();
        }
        if (kitType == KitType.LYNX) {
            if (c813820VpR != null && c813820VpR.LIZ != 0 && objProvideInstance != null && objProvideInstance.hashCode() == c813820VpR.LIZ && !LJIILL()) {
                this.R.run();
                return;
            }
            return;
        }
        if (c813820VpR == null || c813820VpR.LIZ == 0 || (sSWebView = this.k) == null || sSWebView.hashCode() != c813820VpR.LIZ || LJIILL()) {
            return;
        }
        this.R.run();
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public final void setSchemaModelUnion(SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        BDXPageModel bDXPageModel;
        C1548470qHy c1548470qHy;
        String value;
        BDXPageModel bDXPageModel2;
        StringParam title;
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.f3421m = schemaModelUnion.LIZ;
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        StringParam stringParam = null;
        if (iSchemaModel instanceof BDXContainerModel) {
            bDXContainerModel = (BDXContainerModel) iSchemaModel;
        } else {
            bDXContainerModel = null;
        }
        this.n = bDXContainerModel;
        ISchemaModel iSchemaModel2 = schemaModelUnion.LIZJ;
        if (iSchemaModel2 instanceof BDXPageModel) {
            bDXPageModel = (BDXPageModel) iSchemaModel2;
        } else {
            bDXPageModel = null;
        }
        this.o = bDXPageModel;
        ISchemaModel kitModel = schemaModelUnion.getKitModel();
        if ((kitModel instanceof C1548470qHy) && (c1548470qHy = (C1548470qHy) kitModel) != null) {
            BDXPageModel bDXPageModel3 = this.o;
            if (bDXPageModel3 != null && (title = bDXPageModel3.getTitle()) != null) {
                value = title.getValue();
            } else {
                value = null;
            }
            if (TextUtils.isEmpty(value) && (bDXPageModel2 = this.o) != null) {
                StringParam stringParam2 = c1548470qHy.LJJIL;
                if (stringParam2 != null) {
                    stringParam = stringParam2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
                }
                bDXPageModel2.setTitle(stringParam);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer
    public ViewGroup provideRootContainer(Context context) {
        LinearLayout linearLayout;
        DmtStatusView dmtStatusView;
        TextTitleBar textTitleBar;
        DmtStatusView dmtStatusView2;
        BulletCommonTitleBar bulletCommonTitleBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Space space;
        BooleanParam hideNavBar;
        AbsBulletContainerActivity absBulletContainerActivity;
        IBulletActivityWrapper activityWrapper;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = (Activity) context;
        this.z = activity;
        OpenURLHintLayout openURLHintLayout = null;
        if ((activity instanceof AbsBulletContainerActivity) && (absBulletContainerActivity = (AbsBulletContainerActivity) activity) != null && (activityWrapper = absBulletContainerActivity.getActivityWrapper()) != null) {
            activityWrapper.LJI(this.Q);
        }
        View viewInflate = View.inflate(context, LJII(), null);
        this.c = viewInflate;
        if (viewInflate != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hwb);
        } else {
            linearLayout = null;
        }
        this.f3422t = linearLayout;
        View view = this.c;
        if (view != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error_view);
        } else {
            dmtStatusView = null;
        }
        this.u = dmtStatusView;
        View view2 = this.c;
        if (view2 != null) {
            textTitleBar = (TextTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hv6);
        } else {
            textTitleBar = null;
        }
        this.v = textTitleBar;
        View view3 = this.c;
        if (view3 != null) {
            dmtStatusView2 = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.loading_view);
        } else {
            dmtStatusView2 = null;
        }
        this.w = dmtStatusView2;
        TextTitleBar textTitleBar2 = this.v;
        if (textTitleBar2 != null) {
            textTitleBar2.setUseBackIcon(true);
            textTitleBar2.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0qJY
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view4) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view4) throws JSONException {
                    this.a.LJIIIIZZ();
                }
            });
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(activity);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f110274);
        builder.desc(R.string.__res_0x7f110273);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f110272, new ACListenerS63S0100000_26(this, 2));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultView dmtDefaultView = new DmtDefaultView(activity, null);
        dmtDefaultView.setStatus(dmtDefaultStatusBuild);
        DmtStatusView dmtStatusView3 = this.u;
        if (dmtStatusView3 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(activity);
            builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
            dmtStatusView3.setBuilder(builderCreateDefaultBuilder);
        }
        LinearLayout linearLayout2 = this.f3422t;
        if (linearLayout2 != null) {
            if (TiktokSkinHelper.isNightMode()) {
                linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse));
            } else {
                linearLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060005));
            }
        }
        DmtStatusView dmtStatusView4 = this.w;
        if (dmtStatusView4 != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(activity);
            builderCreateDefaultBuilder2.useDefaultLoadingView();
            dmtStatusView4.setBuilder(builderCreateDefaultBuilder2);
        }
        View view4 = this.c;
        if (view4 != null) {
            bulletCommonTitleBar = (BulletCommonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.csw);
        } else {
            bulletCommonTitleBar = null;
        }
        this.d = bulletCommonTitleBar;
        View view5 = this.c;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0qb_res_0x7f0aadf7);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view6 = this.c;
        if (view6 != null) {
            space = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ryv);
        } else {
            space = null;
        }
        this.f = space;
        View view7 = this.c;
        if (view7 != null) {
            openURLHintLayout = (OpenURLHintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.css);
        }
        this.j = openURLHintLayout;
        LJIIIZ();
        BDXPageModel bDXPageModel = this.o;
        if (bDXPageModel != null && (hideNavBar = bDXPageModel.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.d, 8);
            UIUtils.setViewVisibility(this.f, 8);
        }
        View view8 = this.c;
        Intrinsics.checkNotNull(view8, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) view8;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qJP] */
    public AbstractC1549270qJG(ContextProviderFactory providerFactory, IBulletBusiness bulletBusiness) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.a = providerFactory;
        this.b = bulletBusiness;
        this.g = "";
        this.h = "";
        this.i = "";
        this.E = "";
        this.Q = new BaseBulletActivityDelegate() { // from class: X.0qJP
            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onDestroy(Activity activity) {
                AbsBulletContainerActivity absBulletContainerActivity;
                IBulletActivityWrapper activityWrapper;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof AbsBulletContainerActivity) && (absBulletContainerActivity = (AbsBulletContainerActivity) activity) != null && (activityWrapper = absBulletContainerActivity.getActivityWrapper()) != null) {
                    activityWrapper.LJ(this);
                }
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LJIILL()) {
                    return true;
                }
                super.shouldInterceptBackPressedEvent(activity);
                throw null;
            }
        };
        this.R = new Runnable() { // from class: X.0qJS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity = this.a.z;
                if (activity != null) {
                    activity.finish();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Integer numValueOf;
        Window window;
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBaseBulletRootContainer.DefaultImpls.onLoadStart(this, uri, iBulletContainer);
        this.A = false;
        this.s = uri.toString();
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJJJJIZL(this, this.s);
        }
        Activity activity = this.z;
        if (activity != null && (window = activity.getWindow()) != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        } else {
            numValueOf = null;
        }
        this.f3420O = numValueOf;
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        OpenURLHintLayout openURLHintLayout = this.j;
        if (openURLHintLayout != null) {
            openURLHintLayout.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        }
        Integer num = this.f3420O;
        if (num != null) {
            StatusBarUtil.setStatusBarColor(this.z, num.intValue());
        }
        BulletCommonTitleBar bulletCommonTitleBar = this.d;
        if (bulletCommonTitleBar != null && bulletCommonTitleBar.getVisibility() != 8) {
            this.M = Integer.valueOf(bulletCommonTitleBar.getVisibility());
            UIUtils.setViewVisibility(this.d, 8);
        }
        Space space = this.f;
        if (space != null && space.getVisibility() != 8) {
            this.N = Integer.valueOf(space.getVisibility());
            UIUtils.setViewVisibility(this.f, 8);
        }
        DmtStatusView dmtStatusView = this.w;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f3422t;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        DmtStatusView dmtStatusView2 = this.u;
        if (dmtStatusView2 != null) {
            dmtStatusView2.showError(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BooleanParam booleanParam = null;
        if (iKitViewService instanceof IWebKitViewService) {
            View viewRealView = iKitViewService.realView();
            SSWebView sSWebView = this.k;
            if ((sSWebView == null || !Intrinsics.areEqual(sSWebView, viewRealView)) && (viewRealView instanceof SSWebView)) {
                SSWebView sSWebView2 = (SSWebView) viewRealView;
                sSWebView2.setBackgroundColor(0);
                this.k = sSWebView2;
                C1549290qJI c1549290qJI = new C1549290qJI(sSWebView2);
                this.H = c1549290qJI;
                sSWebView2.setWebViewEventDelegate(c1549290qJI);
                C1549510qJe c1549510qJe = C1033090csi.LIZ;
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = c1549510qJe.LIZ();
                if (interfaceC1549190qJ8LIZ2 != null) {
                    interfaceC1549190qJ8LIZ2.LJJIJIL(this, this.k);
                }
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ3 = c1549510qJe.LIZ();
                if (interfaceC1549190qJ8LIZ3 != null) {
                    interfaceC1549190qJ8LIZ3.LJIIL(this, this.k);
                }
                SSWebView sSWebView3 = this.k;
                if (sSWebView3 != null) {
                    ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(sSWebView3, this, 61);
                    AdLandingPageConfig adLandingPageConfigLIZJ = C1545000qCN.LIZJ();
                    if (adLandingPageConfigLIZJ != null) {
                        aLambdaS504S0200000_31.invoke(adLandingPageConfigLIZJ);
                    }
                    C1548470qHy c1548470qHy = this.p;
                    if (c1548470qHy != null) {
                        Boolean value = c1548470qHy.getDisableHardwareAccelerate().getValue();
                        if (value != null) {
                            zBooleanValue = value.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (zBooleanValue) {
                            sSWebView3.setLayerType(1, null);
                        }
                        BooleanParam booleanParam2 = c1548470qHy.LJJIJIIJI;
                        if (booleanParam2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("autoPlayAudio");
                        } else {
                            booleanParam = booleanParam2;
                        }
                        Boolean value2 = booleanParam.getValue();
                        if (value2 != null && value2.booleanValue()) {
                            try {
                                sSWebView3.getSettings().setMediaPlaybackRequiresUserGesture(!c1549510qJe.LIZJ().LJFF());
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.bas66", "inwevcon", "java/lang/Exception", ProfileManager.VERSION);
                                sSWebView3.getSettings().setMediaPlaybackRequiresUserGesture(true);
                            }
                        }
                    }
                }
            }
            this.b.attachWebView(this.k);
            if (iKitViewService instanceof WebKitView) {
                this.b.attachWebJsBridge(((WebKitView) iKitViewService).e);
            }
            this.b.attachMonitor((IMonitorReportService) iKitViewService.getContext().getService(IMonitorReportService.class));
            return;
        }
        if ((iKitViewService instanceof ILynxKitViewService) && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null) {
            boolean z = iKitViewService.getContextProviderFactory() instanceof ContextProviderFactory;
            interfaceC1549190qJ8LIZ.LJIIL(this, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(uri, "uri");
        IBaseBulletRootContainer.DefaultImpls.onLoadUriSuccess(this, uri, iKitViewService);
        this.f3419J = System.currentTimeMillis();
        this.A = true;
        this.s = uri.toString();
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            interfaceC1549190qJ8LIZ.LJIJ(this, this.s);
        }
        Integer num = this.M;
        Uri url = null;
        if (num != null) {
            UIUtils.setViewVisibility(this.d, num.intValue());
            this.M = null;
        }
        Integer num2 = this.N;
        if (num2 != null) {
            UIUtils.setViewVisibility(this.f, num2.intValue());
            this.N = null;
        }
        DmtStatusView dmtStatusView = this.w;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f3422t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LocalTestApi localTestApi = LocalTest.get();
        View view = this.c;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        ISchemaData iSchemaData = this.f3421m;
        String string = uri.toString();
        View view2 = this.c;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fp_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        localTestApi.longPressShowDebugDialog(context, iSchemaData, string, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseCommonBizRootContainer onLoadUriSuccess() url: ");
        ISchemaData iSchemaData2 = this.f3421m;
        if (iSchemaData2 != null) {
            url = iSchemaData2.getUrl();
        }
        sb.append(url);
        StringBuilderCache.release(sb);
        ISchemaData iSchemaData3 = this.f3421m;
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C1553490qQ4.LIZ(iSchemaData3, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02J9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobSearchPageShow$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.l = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01b1  */
    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoadModelSuccess(android.net.Uri r6, com.bytedance.ies.bullet.service.base.IKitViewService r7, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r8) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1549270qJG.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
    }
}
