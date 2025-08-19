package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0q93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542940q93 extends BaseBulletActivityDelegate {
    public final /* synthetic */ C1543260q9Z a;

    public C1542940q93(C1543260q9Z c1543260q9Z) {
        this.a = c1543260q9Z;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStart(Activity activity) {
        this.a.LJIIJJI("onStart");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStop(Activity activity) {
        this.a.LJIIJJI("onStop");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) throws JSONException {
        int i = C1531970prM.LIZ;
        SSWebView sSWebView = this.a.f;
        if (sSWebView != null) {
            sSWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sSWebView, new WebViewClient());
            ViewParent parent = sSWebView.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, sSWebView);
                try {
                    sSWebView.destroy();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ut.RifleWebViewUtils", "clearWebViewOnDestroy", "java/lang/Throwable", ProfileManager.VERSION);
                    C0KZV.LIZIZ("RifleWebViewUtils");
                    IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                    if (iMonitorDepend != null) {
                        iMonitorDepend.ensureNotReachHere(th, "clear WebView OnDestroy failed", null);
                    }
                }
            }
        }
        this.a.LJIIL(activity);
        this.a.LJIIJJI("onDestroy");
        ContextProviderFactory contextProviderFactory = this.a.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZ("activity_destroy");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIJ(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        this.a.LJIIJJI("onResume");
        SSWebView sSWebView = this.a.f;
        if (sSWebView != null) {
            sSWebView.onResume();
            sSWebView.resumeTimers();
        }
        this.a.B = System.currentTimeMillis();
        this.a.LIZ();
        BulletContainerView bulletContainerView = this.a.A;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0q98
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "rifle_container_appear";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
        }
        ContextProviderFactory contextProviderFactory = this.a.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZ("activity_resume");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LIZJ(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        this.a.LJIIJJI("onPause");
        SSWebView sSWebView = this.a.f;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        int i = C1531970prM.LIZ;
        C1543260q9Z c1543260q9Z = this.a;
        Activity activity2 = c1543260q9Z.y;
        SSWebView sSWebView2 = c1543260q9Z.f;
        if (activity2 != null && sSWebView2 != null && activity2.isFinishing()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView2, "about:blank");
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ut.loa15", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleWebViewUtils", "twpauiffin7", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C0KZV.LIZ("RifleWebViewUtils");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1543260q9Z c1543260q9Z2 = this.a;
        long j = jCurrentTimeMillis - c1543260q9Z2.B;
        c1543260q9Z2.B = 0L;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j));
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("h5_stay_time", map);
        }
        this.a.LJIILIIL(activity);
        BulletContainerView bulletContainerView = this.a.A;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.0q97
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "rifle_container_disappear";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return null;
                }
            });
        }
        ContextProviderFactory contextProviderFactory = this.a.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZ("activity_pause");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIILLIIL(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
        this.a.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChangedInner: activity = ");
        sb.append(activity.getPackageName());
        sb.append(", newConfig = ");
        sb.append(configuration);
        StringBuilderCache.release(sb);
        C0KZV.LIZ("rifle-bullet");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        this.a.getClass();
        this.a.LJIIJJI("onCreate");
        ContextProviderFactory contextProviderFactory = this.a.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZ("activity_create");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIIIZ(contextProviderFactory);
        }
    }
}
