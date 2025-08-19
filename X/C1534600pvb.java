package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate;
import com.bytedance.ies.bullet.kit.web.IWebSecureDelegate;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0pvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1534600pvb extends BaseWebGlobalConfigService {
    public static String a;
    public static boolean b;

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public Class<? extends ISchemaModel> getModelType() {
        return C1549160qJ5.class;
    }

    static {
        new Object() { // from class: X.0pvd
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1536090py0(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebSecureDelegate createWebSecureDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IWebSecureDelegate() { // from class: X.0ptF
            public final ISecLinkService LIZ = SecLinkServiceImpl.LJIIJJI();

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LIZIZ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.canGoBack(webView);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LIZJ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.goBack(webView);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final String LIZ(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.onLoadUrl(webView, str);
            }

            @Override // com.bytedance.ies.bullet.kit.web.IWebSecureDelegate
            public final boolean LJ(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return this.LIZ.LJI(webView, str);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return LocalTest.get().getWebViewLoadUrlInterceptorDelegate();
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1521180pZx(providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        IBaseBulletRootContainer iBaseBulletRootContainer;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
        BulletWebChromeClient bulletWebChromeClientProvideWebChromeClientDelegate = null;
        if ((objProvideInstance instanceof IBaseBulletRootContainer) && (iBaseBulletRootContainer = (IBaseBulletRootContainer) objProvideInstance) != null) {
            bulletWebChromeClientProvideWebChromeClientDelegate = iBaseBulletRootContainer.provideWebChromeClientDelegate();
        }
        return new DefaultBulletWebChromeClient(providerFactory, bulletWebChromeClientProvideWebChromeClientDelegate);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
        IBaseBulletRootContainer iBaseBulletRootContainer;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
        BulletWebViewClient bulletWebViewClientProvideWebViewClientDelegate = null;
        if ((objProvideInstance instanceof IBaseBulletRootContainer) && (iBaseBulletRootContainer = (IBaseBulletRootContainer) objProvideInstance) != null) {
            bulletWebViewClientProvideWebViewClientDelegate = iBaseBulletRootContainer.provideWebViewClientDelegate();
        }
        return new C1531900prF(providerFactory, bulletWebViewClientProvideWebViewClientDelegate);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IJavascriptInterfaceDelegate createJavascriptInterfaceDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        final IBulletRootContainer iBulletRootContainer = (IBulletRootContainer) providerFactory.provideInstance(IBulletRootContainer.class);
        if (iBulletRootContainer != null) {
            BulletLogger.INSTANCE.printLog("enable Ad share logic", LogLevel.D, "DefaultWebGlobalConfigService");
            return new IJavascriptInterfaceDelegate(iBulletRootContainer) { // from class: X.0pvc
                public final IBulletRootContainer LIZ;

                @Override // com.bytedance.ies.bullet.kit.web.IJavascriptInterfaceDelegate
                public final Map<String, Object> createJavascriptInterface() {
                    Map<String, Object> mapLJJIJL;
                    InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                    if (interfaceC1549190qJ8LIZ != null && (mapLJJIJL = interfaceC1549190qJ8LIZ.LJJIJL(this.LIZ)) != null) {
                        return mapLJJIJL;
                    }
                    return MapsKt__MapsKt.emptyMap();
                }

                {
                    this.LIZ = iBulletRootContainer;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        C1542610q8W.LIZ.getClass();
        Map<String, Object> mapLIZ = C1542610q8W.LIZ(providerFactory);
        try {
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(mapLIZ);
            if (((Context) providerFactory.provideInstance(Context.class)) != null) {
                mapAsMutableMap.put("search_landing_page_navigation_bar_height", Integer.valueOf(((int) ((UIUtils.getStatusBarHeight(r0) / r0.getResources().getDisplayMetrics().density) + 0.5f)) + 44));
                mapAsMutableMap.put("use_standard_search_landing_page_navigation_bar", 1);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return mapLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def7", "gcon50", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return mapLIZ;
        }
    }

    public final String LJJLIIIJLLLLLLLZ(Context context, WebView webView) {
        String userAgentString;
        WebSettings settings;
        if (webView != null && (settings = webView.getSettings()) != null) {
            userAgentString = settings.getUserAgentString();
        } else {
            userAgentString = null;
        }
        if (!StringUtils.isEmpty(userAgentString)) {
            a = userAgentString;
            return userAgentString;
        }
        if (!StringUtils.isEmpty(a)) {
            return a;
        }
        String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context);
        a = webViewDefaultUserAgent;
        if (!StringUtils.isEmpty(webViewDefaultUserAgent)) {
            return a;
        }
        if (!b && webView == null && context != null && (context instanceof Activity)) {
            b = true;
            try {
                WebView webView2 = new WebView(context);
                a = webView2.getSettings().getUserAgentString();
                webView2.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def7", "gwevdefusag", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applySettings(android.webkit.WebSettings r14, android.webkit.WebView r15, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r16) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534600pvb.applySettings(android.webkit.WebSettings, android.webkit.WebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }
}
