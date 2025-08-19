package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545640qDP {
    @JvmStatic
    public static final void LIZ(Bundle bundle, RifleLoaderBuilder builder, C1552690qOm c1552690qOm, final C1552360qOF c1552360qOF) {
        String strLJJJJ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        AbsDownloadStatusChangeListener absDownloadStatusChangeListener = new AbsDownloadStatusChangeListener() { // from class: X.0qkb
            public DownloadModel a;

            @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                if (downloadDepend != null) {
                    downloadDepend.LIZIZ(this.a);
                }
            }

            @Override // com.ss.android.download.api.config.AbsDownloadStatusChangeListener, com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                this.a = downloadModel;
            }
        };
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(AbsDownloadStatusChangeListener.class, absDownloadStatusChangeListener);
        AbstractC1544250qBA abstractC1544250qBA = new AbstractC1544250qBA() { // from class: X.0qDR
            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getOfflineRootDir() {
                return "offlineX";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final IResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoAccessKey() {
                String strLJIILJJIL;
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null && (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable")) != null) {
                    return strLJIILJJIL;
                }
                return "";
            }
        };
        builder.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
        bundle.putString("rifle_id", bundle.getString("aweme_id"));
        Object obj = bundle.get("creative_id");
        String string = bundle.getString("aweme_creative_id", "");
        if ((obj == null || Intrinsics.areEqual(obj, "0")) && !TextUtils.isEmpty(string)) {
            bundle.putString("creative_id", string);
        }
        String string2 = bundle.getString(Constants.PACKAGE_NAME);
        String string3 = bundle.getString("aweme_package_name");
        if (TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
            bundle.putString(Constants.PACKAGE_NAME, string3);
        }
        String string4 = bundle.getString("group_id");
        String string5 = bundle.getString("aweme_group_id");
        if (TextUtils.isEmpty(string4) && !TextUtils.isEmpty(string5)) {
            bundle.putString("group_id", string5);
        }
        int i = bundle.getInt("bundle_app_ad_from");
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            strLJJJJ = interfaceC1549190qJ8LIZ.LJJJJ(i);
        } else {
            strLJJJJ = null;
        }
        bundle.putString("bundle_app_ad_event", strLJJJJ);
        builder.params(bundle);
        builder.LJJIIZ = c1552690qOm;
        builder.LJJIJIL = true;
        builder.LJ = contextProviderFactory;
        builder.LJJIJ = new AbsTitleBarIconResIdProvider() { // from class: X.0qAc
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider
            public final TitleBarIconRes nightStyle() {
                return new TitleBarIconRes(Integer.valueOf(R.drawable.__res_0x7f080e83), null, Integer.valueOf(R.drawable.__res_0x7f080e8f), Integer.valueOf(R.drawable.__res_0x7f080e95), null);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider
            public final TitleBarIconRes immersiveStyle() {
                return new TitleBarIconRes(Integer.valueOf(R.drawable.__res_0x7f080e82), Integer.valueOf(R.drawable.__res_0x7f080e88), Integer.valueOf(R.drawable.__res_0x7f080e8e), Integer.valueOf(R.drawable.__res_0x7f080e94), Integer.valueOf(R.drawable.__res_0x7f080e8a));
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider
            public final TitleBarIconRes normalStyle() {
                return new TitleBarIconRes(Integer.valueOf(R.drawable.__res_0x7f080e84), Integer.valueOf(R.drawable.__res_0x7f080e89), Integer.valueOf(R.drawable.__res_0x7f080e90), Integer.valueOf(R.drawable.__res_0x7f080e96), Integer.valueOf(R.drawable.__res_0x7f080e8b));
            }
        };
        builder.LJFF = new C0W87(c1552360qOF) { // from class: X.0W8N
            public final BulletWebViewClient b;

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i2, String str, String str2) {
            }

            {
                this.b = c1552360qOF;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                BulletWebViewClient bulletWebViewClient = this.b;
                if (bulletWebViewClient != null) {
                    try {
                        bulletWebViewClient.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                    } catch (YieldError e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.pla44", "orec3hter", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
                    }
                }
                super.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
            }
        };
        builder.resourceLoaderDepend(abstractC1544250qBA);
        builder.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQv
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int getGravity() {
                return 17;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onWebProgressUpdate(WebView webView, int i2) {
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final void onLoadStart() {
                ILoadingViewSetter.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final FrameLayout.LayoutParams getLayoutParams() {
                return ILoadingViewSetter.DefaultImpls.getLayoutParams(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final int[] getMargin() {
                return ILoadingViewSetter.DefaultImpls.getMargin(this);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
            public final View getLoadingView(Context context) {
                return ILoadingViewSetter.DefaultImpls.getLoadingView(this, context);
            }
        });
    }
}
