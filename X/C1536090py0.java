package X;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.lynx.webview.mixrender.Mixrender;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0py0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536090py0 extends IBulletLoadLifeCycle.Base {
    public WeakReference<IKitViewService> a;
    public final Map<WebView, Mixrender> b = new LinkedHashMap();
    public C1223820hqL c;
    public final /* synthetic */ ContextProviderFactory d;

    public C1536090py0(ContextProviderFactory contextProviderFactory) {
        this.d = contextProviderFactory;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) {
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        WeakReference<IKitViewService> weakReference = this.a;
        if (weakReference != null && (iKitViewService = weakReference.get()) != null) {
            iKitViewService.sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        View viewRealView;
        Integer numValueOf;
        SSWebView sSWebView;
        WebView webView;
        Intrinsics.checkNotNullParameter(uri, "uri");
        View viewRealView2 = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
            Map<WebView, Mixrender> map = this.b;
            Mixrender mixrender = new Mixrender();
            mixrender.attach(webView);
            map.put(webView, mixrender);
        }
        boolean zEnableThirdPartyWebUi = IConditionCallKt.enableThirdPartyWebUi((BulletContext) this.d.provideInstance(BulletContext.class));
        C840940Ws5 c840940Ws5 = (C840940Ws5) this.d.provideInstance(C840940Ws5.class);
        if (c840940Ws5 != null) {
            numValueOf = Integer.valueOf(c840940Ws5.getLabelHeight());
        } else {
            numValueOf = null;
        }
        if (zEnableThirdPartyWebUi && numValueOf != null) {
            if (iKitViewService != null) {
                viewRealView2 = iKitViewService.realView();
            }
            if ((viewRealView2 instanceof SSWebView) && (sSWebView = (SSWebView) viewRealView2) != null) {
                C1223820hqL c1223820hqL = new C1223820hqL(sSWebView, numValueOf.intValue());
                this.c = c1223820hqL;
                sSWebView.setWebViewEventDelegate(c1223820hqL);
                sSWebView.setWebViewScrollDelegate(new SSWebView.WebViewScrollDelegate() { // from class: X.0py1
                    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewScrollDelegate
                    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
                        C1223820hqL c1223820hqL2 = this.LIZ.c;
                        if (c1223820hqL2 != null) {
                            c1223820hqL2.LIZLLL = z2;
                        }
                    }
                });
            }
        }
        if (iKitViewService != null) {
            this.a = new WeakReference<>(iKitViewService);
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof WebView) && viewRealView != null) {
            Mixrender mixrender = (Mixrender) ((LinkedHashMap) this.b).get(viewRealView);
            if (mixrender != null) {
                mixrender.detach();
            }
            this.b.remove(viewRealView);
        }
        WeakReference<IKitViewService> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
        }
        EventBusWrapper.unregister(this);
    }
}
