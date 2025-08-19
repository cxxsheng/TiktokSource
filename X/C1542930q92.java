package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542930q92 extends BaseBulletActivityDelegate {
    public final /* synthetic */ AbstractC1543270q9a a;

    public C1542930q92(AbstractC1543270q9a abstractC1543270q9a) {
        this.a = abstractC1543270q9a;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStart(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.LJIIJJI("onStart");
        this.a.G = true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStop(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.LJIIJJI("onStop");
        this.a.G = false;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.LJIIJJI("onResume");
        SSWebView sSWebView = this.a.H;
        if (sSWebView != null) {
            sSWebView.onResume();
            sSWebView.resumeTimers();
        }
        this.a.h = System.currentTimeMillis();
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        abstractC1543270q9a.getClass();
        abstractC1543270q9a.LIZ();
        BulletContainerView bulletContainerView = this.a.M;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0q96
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "visible";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = C1531990prO.LIZ;
        SSWebView sSWebView = this.a.H;
        if (sSWebView != null) {
            sSWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sSWebView, new WebViewClient());
            ViewParent parent = sSWebView.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, sSWebView);
                try {
                    sSWebView.destroy();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sif.ut.SifWebViewUtils", "clearWebViewOnDestroy", "java/lang/Throwable", ProfileManager.VERSION);
                    SifLogger.e("SifWebViewUtils", "clear WebView OnDestroy failed", th);
                    IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                    if (iMonitorDepend != null) {
                        iMonitorDepend.ensureNotReachHere(th, "clear WebView OnDestroy failed", null);
                    }
                }
            }
        }
        this.a.getClass();
        BulletContainerView bulletContainerView = this.a.M;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0q94
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "close";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
        }
        this.a.LJIIJJI("onDestroy");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.LJIIJJI("onPause");
        SSWebView sSWebView = this.a.H;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        int i = C1531990prO.LIZ;
        AbstractC1543270q9a abstractC1543270q9a = this.a;
        Activity activity2 = abstractC1543270q9a.K;
        SSWebView sSWebView2 = abstractC1543270q9a.H;
        if (activity2 != null && sSWebView2 != null && activity2.isFinishing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView2, "about:blank");
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.webx.ba.uti.loa15", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifWebViewUtils", "twpauiffin7", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            SifLogger.d("SifWebViewUtils", "tweak webview pause when finishing");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC1543270q9a abstractC1543270q9a2 = this.a;
        long j = jCurrentTimeMillis - abstractC1543270q9a2.h;
        abstractC1543270q9a2.h = 0L;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", String.valueOf(j));
        Lazy lazy = SifLog.LIZ;
        C1541980q7V c1541980q7V = new C1541980q7V();
        c1541980q7V.LJFF = "h5_stay_time";
        c1541980q7V.LIZJ(jSONObject);
        c1541980q7V.LJFF(false);
        AbstractC1543270q9a abstractC1543270q9a3 = this.a;
        abstractC1543270q9a3.getClass();
        abstractC1543270q9a3.LJIILLIIL();
        BulletContainerView bulletContainerView = this.a.M;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0q95
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "invisible";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.getClass();
        this.a.LJIIJJI("onCreate");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChangedInner: activity = ");
        sb.append(activity.getPackageName());
        sb.append(", newConfig = ");
        sb.append(configuration);
        SifLogger.d("sif-bullet", StringBuilderCache.release(sb));
    }
}
