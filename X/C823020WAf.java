package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.settings.WebViewCSRFSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* renamed from: X.0WAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823020WAf extends C0W74 implements InterfaceC1157100g6j, InterfaceC1525820phR {
    public final Context a;
    public WeakReference<Activity> b;
    public C1157710g7i c;
    public ISecLinkStrategy d;
    public boolean e;

    @Override // X.InterfaceC1525820phR
    public final boolean LIZJ() {
        if (this.e && SecLinkFacade.isSafeLinkEnable()) {
            return true;
        }
        return false;
    }

    @Override // X.C0W74, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // X.C0W74, android.webkit.WebView
    public final boolean canGoBack() {
        if (LIZJ() && this.d != null) {
            if (LJJ(this) && this.d.canGoBack()) {
                return true;
            }
            return false;
        }
        return LJJ(this);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        C1157710g7i c1157710g7i = this.c;
        if (c1157710g7i != null) {
            String url = getUrl();
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().destroy(this, url);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_destory_;common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        }
        super.destroy();
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public Activity getActivity() {
        Activity activity;
        Context context = this.a;
        if (context != null && (context instanceof Activity)) {
            return (Activity) context;
        }
        WeakReference<Activity> weakReference = this.b;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            return activity;
        }
        Activity contextActivity = getContextActivity();
        if (contextActivity != null) {
            return contextActivity;
        }
        return null;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1157710g7i c1157710g7i = this.c;
        if (c1157710g7i != null) {
            String url = getUrl();
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().onAttachedToWindow(this, url);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_attach_window_;common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0W74, android.webkit.WebView
    public final void reload() {
        super.reload();
        C1157710g7i c1157710g7i = this.c;
        if (c1157710g7i != null) {
            String url = getUrl();
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().reload(this, url);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_reload_;common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0052 A[LOOP:2: B:26:0x0045->B:33:0x0052, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewParent] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.app.Activity getContextActivity() {
        /*
            r3 = this;
            android.content.Context r2 = r3.getContext()
            if (r2 == 0) goto L21
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto Lf
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        Ld:
            if (r2 == 0) goto L21
        Lf:
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L21
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto L1a
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        L1a:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            goto Ld
        L21:
            android.view.ViewParent r1 = r3.getParent()
        L25:
            if (r1 == 0) goto L45
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L3b
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            android.content.Context r0 = r0.getContext()
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 != 0) goto L3b
            android.view.ViewParent r1 = r1.getParent()
            goto L25
        L3b:
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L45
            android.view.View r1 = (android.view.View) r1
            android.content.Context r2 = r1.getContext()
        L45:
            if (r2 == 0) goto L59
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L59
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto L52
            android.app.Activity r2 = (android.app.Activity) r2
            return r2
        L52:
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            android.content.Context r2 = r2.getBaseContext()
            goto L45
        L59:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C823020WAf.getContextActivity():android.app.Activity");
    }

    public final void LJJIII() {
        WebSettings settings = getSettings();
        boolean z = true;
        try {
            settings.setJavaScriptEnabled(true);
            settings.setSupportZoom(false);
            settings.setSupportMultipleWindows(false);
            settings.setBuiltInZoomControls(false);
            settings.setAppCacheEnabled(true);
            settings.setDisplayZoomControls(false);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setBlockNetworkImage(false);
            settings.setMediaPlaybackRequiresUserGesture(true);
            settings.setMixedContentMode(0);
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
            settings.setCacheMode(-1);
            C1155470g46.LIZ(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebView", "in", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1157710g7i c1157710g7i = this.c;
        if (c1157710g7i != null) {
            c1157710g7i.getClass();
            LuckyCatConfigManager.getInstance().handleViewCreate(this);
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_sec_link");
        if (!(objLJIIJ instanceof Boolean) || !((Boolean) objLJIIJ).booleanValue() || LuckyCatConfigManager.getInstance().getSecLinkConfigure() == null) {
            z = false;
        }
        this.e = z;
        if (z) {
            if (!SecLinkFacade.isSafeLinkEnable()) {
                LuckyCatConfigManager.getInstance().initSecLink(LuckyCatConfigManager.getInstance().getAppContext());
            }
            C1160410gC4.LIZJ("LuckyCatWebView", "SecLink isInit: " + SecLinkFacade.isSafeLinkEnable());
            this.d = SecLinkFacade.generateAsyncStrategy(this, "luckycat");
        }
    }

    @Override // X.C0W74, android.webkit.WebView
    public final void goBack() {
        ISecLinkStrategy iSecLinkStrategy;
        C1157710g7i c1157710g7i = this.c;
        if (c1157710g7i != null) {
            LuckyCatConfigManager.getInstance().goBack(this, getUrl());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ug_sdk_luckycat_webview_go_back_;common_params:");
            sb.append(c1157710g7i.LJFF(c1157710g7i.c));
            C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
        }
        if (LIZJ() && (iSecLinkStrategy = this.d) != null && iSecLinkStrategy.handleGoBack()) {
            return;
        }
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LJIJJ(this);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C823020WAf.class.getCanonicalName());
        sb2.append("@");
        sb2.append(hashCode());
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb3.append(!zGoBack);
        StringBuilderCache.release(sb3);
        if (zGoBack) {
            return;
        }
        LJIJJ(this);
    }

    @Override // X.InterfaceC1157100g6j
    public final void LJIJ(C1157710g7i c1157710g7i) {
        this.c = c1157710g7i;
    }

    @Override // X.InterfaceC1157100g6j
    public final void updateActivity(Activity activity) {
        this.b = new WeakReference<>(activity);
    }

    @Override // X.InterfaceC1525820phR
    public final void LIZIZ(String str) {
        ISecLinkStrategy iSecLinkStrategy;
        if (LIZJ() && (iSecLinkStrategy = this.d) != null) {
            iSecLinkStrategy.handleOverrideUrlLoading(str);
        }
    }

    public static boolean LJJ(C0W74 c0w74) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.MultiPlatformLancet)) {
            return LJIJI(c0w74);
        }
        boolean zLJIJI = LJIJI(c0w74);
        if (zLJIJI) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(c0w74);
        }
        return zLJIJI;
    }

    @Override // X.C0W74, android.webkit.WebView
    public final void loadUrl(String str) {
        ISecLinkStrategy iSecLinkStrategy;
        if (LIZJ() && (iSecLinkStrategy = this.d) != null) {
            String strHandleLoadUrl = iSecLinkStrategy.handleLoadUrl(str);
            if (!TextUtils.isEmpty(strHandleLoadUrl)) {
                LJJIFFI(this, strHandleLoadUrl);
                return;
            }
        }
        LJJIFFI(this, str);
    }

    public static boolean LJIJI(C0W74 c0w74) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(c0w74);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void LJIJJ(C0W74 c0w74) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(c0w74);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    @Override // X.C0W74, android.webkit.WebView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.LuckyCatWebView", "com_bytedance_ug_sdk_luckycat_impl_browser_webview_LuckyCatWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C823020WAf(Context context) {
        super(context);
        this.a = context;
        LJJIII();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && WebViewCSRFSettings.INSTANCE.get()) {
            WebSettings settings = getSettings();
            String userAgentString = settings.getUserAgentString();
            if (!userAgentString.contains("BytedanceWebview/d8a21c6")) {
                StringBuilder sb = new StringBuilder(userAgentString);
                if (!TextUtils.isEmpty(sb)) {
                    sb.append(" ");
                }
                sb.append("BytedanceWebview/d8a21c6");
                GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, sb.toString());
            }
        }
    }

    @Override // X.InterfaceC1157100g6j
    public final void LJIIJ(int i, int i2) {
        setMeasuredDimension(i, i2);
    }

    @Override // X.InterfaceC1157100g6j
    public final void LIZ(int i, int i2) {
        layout(0, 0, i, i2);
    }

    @Override // com.bytedance.sdk.bridge.js.webview.IWebView
    public final void evaluateJavascript(String str, Object obj) {
        if (obj instanceof ValueCallback) {
            evaluateJavascript(str, (ValueCallback<String>) obj);
        } else {
            evaluateJavascript(str, (ValueCallback<String>) null);
        }
    }

    public static void LJIJJLI(C0W74 c0w74, String str) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.SecLinkLancet)) {
            LJJII(c0w74, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c0w74, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJJII(c0w74, str);
    }

    public static void LJIL(C0W74 c0w74, String str) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.SecWebViewLancet)) {
            LJIJJLI(c0w74, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(c0w74, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJIJJLI(c0w74, str);
    }

    public static void LJJI(C0W74 c0w74, String str) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.MultiPlatformLancet)) {
            LJIL(c0w74, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(c0w74, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(c0w74, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LJIL(c0w74, str);
    }

    public static void LJJIFFI(C0W74 c0w74, String str) {
        if (C0WN4.LIZIZ(c0w74, HostLancetType.WebViewLancet)) {
            LJJI(c0w74, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(c0w74, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LJJI(c0w74, str);
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callLoadWebViewUrl(str, c0w74);
        }
    }

    public static void LJJII(C0W74 c0w74, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, c0w74)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, c0w74, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(200295568);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/ug/sdk/luckycat/impl/browser/webview/SSWebView", "loadUrl", c0w74, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }
}
