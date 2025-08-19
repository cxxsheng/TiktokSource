package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ad.bullet.container.IBaseBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0qVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556830qVS implements AnonymousClass1962 {
    public final Bundle LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1557040qVn LIZJ;
    public final ILynxClientDelegate.Base LIZLLL;
    public final IBulletLifeCycle.Base LJ;
    public final InterfaceC1556820qVR LJFF;
    public boolean LJI;
    public final List<Runnable> LJII;
    public ContextProviderFactory LJIIIIZZ;

    @Override // X.AnonymousClass1962
    public final SSWebView LIZJ() {
        return this.LJFF.getSSWebView();
    }

    @Override // X.AnonymousClass1962
    public final BulletContainerView getView() {
        return this.LJFF.getView();
    }

    @Override // X.AnonymousClass1962
    public final void hideLoadingView() {
        this.LJFF.getView().dispatchHideLoading();
    }

    @Override // X.AnonymousClass1962
    public final void showLoadingView() {
        this.LJFF.getView().dispatchShowLoading();
    }

    @Override // X.AnonymousClass1962
    public final void LIZIZ() {
        IBulletBusiness bulletBusiness;
        IBaseBulletRootContainer rootContainerView = this.LJFF.getRootContainerView();
        if (rootContainerView != null && (bulletBusiness = rootContainerView.getBulletBusiness()) != null) {
            bulletBusiness.setPopupEnable(false);
        }
    }

    @Override // X.AnonymousClass1962
    public final void destroy() {
        this.LJFF.getView().release();
        C1545000qCN.LIZ(this.LJFF.getSSWebView());
    }

    @Override // X.AnonymousClass1962
    public final void loadUrl(String str) {
        LIZ(null, str);
    }

    @Override // X.AnonymousClass1962
    public final void setContextProvider(ContextProviderFactory contextProviderFactory) {
        if (contextProviderFactory == null) {
            return;
        }
        this.LJIIIIZZ = contextProviderFactory;
    }

    @Override // X.AnonymousClass1962
    public final void setCanScrollVertically(final boolean z) {
        if (this.LJI) {
            this.LJFF.setCanScrollVertically(z);
            return;
        }
        ((ArrayList) this.LJII).add(new Runnable() { // from class: X.0qVU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setCanScrollVertically(z);
            }
        });
    }

    @Override // X.AnonymousClass1962
    public final void setEnableScrollControl(final boolean z) {
        if (this.LJI) {
            this.LJFF.setEnableScrollControl(z);
            return;
        }
        ((ArrayList) this.LJII).add(new Runnable() { // from class: X.0qVV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setEnableScrollControl(z);
            }
        });
    }

    @Override // X.AnonymousClass1962
    public final void sendJsEvent(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJFF.onEvent(event, jSONObject);
    }

    @Override // X.AnonymousClass1962
    public final void LIZ(Bundle bundle, String str) {
        if (str == null) {
            return;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "javascript", false, 2, null)) {
            SSWebView sSWebView = this.LJFF.getSSWebView();
            if (sSWebView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, str);
                return;
            }
            return;
        }
        IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0qVT
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IBulletLifeCycle.Base base2 = this.a.LJ;
                if (base2 != null) {
                    base2.onLoadFail(uri, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                IBulletLifeCycle.Base base2 = this.a.LJ;
                if (base2 != null) {
                    base2.onLoadUriSuccess(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                C1556830qVS c1556830qVS = this.a;
                c1556830qVS.LJI = true;
                Iterator<Runnable> it = c1556830qVS.LJII.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                IBulletLifeCycle.Base base2 = this.a.LJ;
                if (base2 != null) {
                    base2.onKitViewCreate(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                IBulletLifeCycle.Base base2 = this.a.LJ;
                if (base2 != null) {
                    base2.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                }
            }
        };
        base.setLynxClient(this.LIZLLL);
        if (bundle != null) {
            this.LIZ.putAll(bundle);
        }
        this.LJFF.LJIL(BulletUriBuilder.LIZIZ(str, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), this.LIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), this.LIZ, this.LJIIIIZZ, base);
    }

    public C1556830qVS(FragmentActivity activity, Bundle params, LifecycleOwner lifecycleOwner, C1557070qVq c1557070qVq, AnonymousClass1964 anonymousClass1964, AnonymousClass1961 anonymousClass1961) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = params;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = c1557070qVq;
        this.LIZLLL = anonymousClass1964;
        this.LJ = anonymousClass1961;
        IAdLandPageService.Companion.getClass();
        InterfaceC1556820qVR interfaceC1556820qVRCreateCommonBizWebView = C1550160qKh.LIZ().createCommonBizWebView(activity);
        this.LJFF = interfaceC1556820qVRCreateCommonBizWebView;
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ContextProviderFactory();
        params.putInt("bundle_webview_background", 0);
        interfaceC1556820qVRCreateCommonBizWebView.LJIJJ(BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid(), new BulletWebViewClient() { // from class: X.0qVm
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    c1556830qVS.LIZJ();
                    interfaceC1557040qVn.onPageFinished(str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    c1556830qVS.LIZJ();
                    interfaceC1557040qVn.LIZLLL(str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    interfaceC1557040qVn.LJ(c1556830qVS.LIZJ(), sslError);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
                C1557050qVo c1557050qVo;
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    c1556830qVS.LIZJ();
                    C1557060qVp c1557060qVp = null;
                    if (iWebResourceRequest != null) {
                        this.b.getClass();
                        c1557050qVo = new C1557050qVo(iWebResourceRequest);
                    } else {
                        c1557050qVo = null;
                    }
                    if (iWebResourceError != null) {
                        this.b.getClass();
                        c1557060qVp = new C1557060qVp(iWebResourceError);
                    }
                    interfaceC1557040qVn.LIZIZ(c1557050qVo, c1557060qVp);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                C1557050qVo c1557050qVo;
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    SSWebView sSWebViewLIZJ = c1556830qVS.LIZJ();
                    C1557080qVr c1557080qVr = null;
                    if (iWebResourceRequest != null) {
                        this.b.getClass();
                        c1557050qVo = new C1557050qVo(iWebResourceRequest);
                    } else {
                        c1557050qVo = null;
                    }
                    if (webResourceResponse != null) {
                        this.b.getClass();
                        c1557080qVr = new C1557080qVr(webResourceResponse);
                    }
                    interfaceC1557040qVn.LIZJ(sSWebViewLIZJ, c1557050qVo, c1557080qVr);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                C1556830qVS c1556830qVS = this.b;
                InterfaceC1557040qVn interfaceC1557040qVn = c1556830qVS.LIZJ;
                if (interfaceC1557040qVn != null) {
                    c1556830qVS.LIZJ();
                    interfaceC1557040qVn.LIZ(i, str, str2);
                }
            }
        }, new C1541590q6s(activity), lifecycleOwner);
    }
}
