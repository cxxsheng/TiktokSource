package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19CA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19CA implements InterfaceC215344199f {
    public final String LIZ;
    public final FrameLayout LIZIZ;
    public IRifleContainerViewHandler LIZJ;
    public final Bundle LIZLLL;
    public BulletWebViewClient LJ;

    @Override // X.InterfaceC215344199f
    public final View getLayout() {
        FrameLayout frameLayout = this.LIZIZ;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }

    @Override // X.InterfaceC215344199f
    public final void LIZIZ() {
        IRifleContainerHandler iRifleContainerHandlerLoad;
        final FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(this.LIZ, new ContainerViewStrategy() { // from class: X.19CM
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final boolean needAutoReleaseWhenDetached() {
                    return false;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    return frameLayout;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return frameLayout.getContext();
                }
            });
            rifleLoaderBuilderWith.LJFF = this.LJ;
            rifleLoaderBuilderWith.params(this.LIZLLL);
            rifleLoaderBuilderWith.uriLoadDelegate(new IBulletLifeCycle.Base() { // from class: X.0ptA
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    SSWebView sSWebView;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    View viewRealView = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    }
                    if ((viewRealView instanceof SSWebView) && (sSWebView = (SSWebView) viewRealView) != null) {
                        sSWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
                        sSWebView.setCanTouch(false);
                    }
                }
            });
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            IRifleContainerViewHandler iRifleContainerViewHandler = null;
            if (iAdHybridServiceLIZ != null) {
                iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            } else {
                iRifleContainerHandlerLoad = null;
            }
            if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            }
            this.LIZJ = iRifleContainerViewHandler;
        }
    }

    @Override // X.InterfaceC215344199f
    public final void LIZ(final C215340199b callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ != null) {
            this.LIZLLL.putString("url", this.LIZ);
            this.LJ = new BulletWebViewClient() { // from class: X.19CF
                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    callback.LIZ();
                }

                @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    CharSequence description;
                    String str = null;
                    if (webResourceError != null) {
                        description = webResourceError.getDescription();
                    } else {
                        description = null;
                    }
                    if (description instanceof String) {
                        str = (String) description;
                    }
                    callback.onReceivedError(str);
                }

                @Override // android.webkit.WebViewClient
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    callback.onReceivedError(str);
                }
            };
        }
    }

    public C19CA(Context context, String materialUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(materialUrl, "materialUrl");
        this.LIZ = materialUrl;
        this.LIZLLL = new Bundle();
        this.LJ = new BulletWebViewClient();
        if (context instanceof FragmentActivity) {
            this.LIZIZ = new FrameLayout(context);
        }
    }
}
