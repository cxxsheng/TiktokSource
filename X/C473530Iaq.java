package X;

import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.util.VideoFullScreenHelper;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.Map;

/* renamed from: X.0Iaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473530Iaq extends C473540Iar {
    public boolean b;
    public VideoFullScreenHelper c;
    public long d;
    public volatile boolean e;

    public VideoFullScreenHelper getVideoFullScreenHelper() {
        return this.c;
    }

    @Override // X.C473540Iar, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.e = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.d;
        if (jElapsedRealtime - j > 5000) {
            C0J9U.LIZLLL(new Runnable() { // from class: X.0Iat
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.webkit.WebView*/.destroy();
                }
            }, true);
        } else {
            C0J9U.LIZJ(new Runnable() { // from class: X.0Iau
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.webkit.WebView*/.destroy();
                }
            }, 5000 - (jElapsedRealtime - j));
        }
    }

    public void setDisableScroll(boolean z) {
        this.b = z;
    }

    public void setVideoFullScreenHelper(VideoFullScreenHelper videoFullScreenHelper) {
        this.c = videoFullScreenHelper;
    }

    @Override // android.webkit.WebView
    public final void loadUrl(final String str) {
        if (this.e) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Iao
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.b.d = SystemClock.elapsedRealtime();
                    C473530Iaq c473530Iaq = this.b;
                    String str2 = str;
                    if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.WebViewLancet)) {
                        C473530Iaq.LJ(c473530Iaq, str2);
                        return;
                    }
                    String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(c473530Iaq, str2);
                    if (!TextUtils.isEmpty(strOnLoadUrl)) {
                        str2 = strOnLoadUrl;
                    }
                    C473530Iaq.LJ(c473530Iaq, str2);
                    if (EnableUIActionAddFeMsgSetting.enable) {
                        UIActionUtil.INSTANCE.callLoadWebViewUrl(str2, c473530Iaq);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.NestWebView$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("NestWebView", "load url ", str, " ", e);
                }
            }
        }, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            MotionEvent.obtain(motionEvent);
        }
        AppBrandLogger.d("NestWebView", "dispatchTouchEvent: consumed = ", Boolean.valueOf(zDispatchTouchEvent), " event action = ", Integer.valueOf(motionEvent.getAction()));
        return zDispatchTouchEvent;
    }

    @Override // X.C473540Iar, android.webkit.WebView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.NestWebView", "com_minigame_merge_miniapp_view_webcore_NestWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView
    public final void loadUrl(final String str, final Map<String, String> map) {
        if (this.e) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Ian
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.c.d = SystemClock.elapsedRealtime();
                    C473530Iaq c473530Iaq = this.c;
                    String str2 = str;
                    Map map2 = map;
                    if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.WebViewLancet)) {
                        C473530Iaq.LJFF(c473530Iaq, str2, map2);
                        return;
                    }
                    String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyUrlHelper().onLoadUrl(c473530Iaq, str2);
                    if (!TextUtils.isEmpty(strOnLoadUrl)) {
                        str2 = strOnLoadUrl;
                    }
                    C473530Iaq.LJFF(c473530Iaq, str2, map2);
                    if (EnableUIActionAddFeMsgSetting.enable) {
                        UIActionUtil.INSTANCE.callLoadWebViewUrl(str2, c473530Iaq);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.NestWebView$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("NestWebView", "load url 2", str, " ", e);
                }
            }
        }, true);
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.b) {
            super.scrollTo(0, 0);
        } else {
            super.scrollTo(i, i2);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void setLayerType(int i, Paint paint) {
        if (this.e) {
            return;
        }
        super.setLayerType(i, paint);
    }

    public static void LIZ(C473530Iaq c473530Iaq, String str) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.SecLinkLancet)) {
            LJI(c473530Iaq, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c473530Iaq, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJI(c473530Iaq, str);
    }

    public static void LIZJ(C473530Iaq c473530Iaq, String str) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.SecWebViewLancet)) {
            LIZ(c473530Iaq, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LIZ(c473530Iaq, str);
    }

    public static void LJ(C473530Iaq c473530Iaq, String str) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.MultiPlatformLancet)) {
            LIZJ(c473530Iaq, str);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LIZJ(c473530Iaq, str);
    }

    @Override // X.C473540Iar, android.webkit.WebView
    public final void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.e) {
            ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("NestWebView_evluatejs_while_destroyed");
        } else {
            this.d = SystemClock.elapsedRealtime();
            super.evaluateJavascript(str, valueCallback);
            throw null;
        }
    }

    public static void LJI(C473530Iaq c473530Iaq, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, c473530Iaq)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, c473530Iaq, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-2096186972);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/minigame/merge/miniapp/view/webcore/TTWebViewSupportWebView", "loadUrl", c473530Iaq, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    @Override // android.webkit.WebView
    public final void loadData(final String str, final String str2, final String str3) {
        if (this.e) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Ias
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.d.d = SystemClock.currentThreadTimeMillis();
                    super/*android.webkit.WebView*/.loadData(str, str2, str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.NestWebView$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("NestWebView", "loadData", e);
                }
            }
        }, true);
    }

    public static void LIZIZ(C473530Iaq c473530Iaq, String str, Map map) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.SecLinkLancet)) {
            LJII(c473530Iaq, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c473530Iaq, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJII(c473530Iaq, str, map);
    }

    public static void LIZLLL(C473530Iaq c473530Iaq, String str, Map map) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.SecWebViewLancet)) {
            LIZIZ(c473530Iaq, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        LIZIZ(c473530Iaq, str, map);
    }

    public static void LJFF(C473530Iaq c473530Iaq, String str, Map map) {
        if (C0WN4.LIZIZ(c473530Iaq, HostLancetType.MultiPlatformLancet)) {
            LIZLLL(c473530Iaq, str, map);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            str = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(c473530Iaq, str);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            str = strOnLoadUrl2;
        }
        LIZLLL(c473530Iaq, str, map);
    }

    public static void LJII(C473530Iaq c473530Iaq, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, c473530Iaq)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, c473530Iaq, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(498203648);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/minigame/merge/miniapp/view/webcore/TTWebViewSupportWebView", "loadUrl", c473530Iaq, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, map);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (this.b) {
            super.scrollTo(0, 0);
        } else {
            super.onOverScrolled(i, i2, z, z2);
        }
    }

    @Override // android.webkit.WebView
    public final void loadDataWithBaseURL(final String str, final String str2, final String str3, final String str4, final String str5) {
        if (this.e) {
            return;
        }
        C0J9U.LIZLLL(new Runnable() { // from class: X.0Iap
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f.d = SystemClock.currentThreadTimeMillis();
                    super/*android.webkit.WebView*/.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.NestWebView$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("NestWebView", "loadDataWithBaseURL", e);
                }
            }
        }, true);
    }
}
