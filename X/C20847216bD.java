package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20847216bD implements InterfaceC20610815eB {
    public BulletContainerView LIZ;

    @Override // X.InterfaceC20610815eB
    public final void onPause() {
        BulletContainerView bulletContainerView = this.LIZ;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterBackground();
        }
    }

    @Override // X.InterfaceC20610815eB
    public final void onResume() {
        BulletContainerView bulletContainerView = this.LIZ;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterForeground();
        }
    }

    @Override // X.InterfaceC20610815eB
    public final View LIZ(Context context, C20847416bF request, final C20610715eA listener) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d272d, null, false);
        this.LIZ = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vwk);
        View bulletLoadingView = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(context);
        BulletContainerView bulletContainerView = this.LIZ;
        if (bulletContainerView != null) {
            IBulletContainer.DefaultImpls.setLoadingView$default(bulletContainerView, bulletLoadingView, 0, 0, 0, 0, 0, 62, null);
        }
        BulletContainerView bulletContainerView2 = this.LIZ;
        if (bulletContainerView2 != null) {
            bulletContainerView2.setAutoReleasableWhenDetached(true);
        }
        BulletContainerView bulletContainerView3 = this.LIZ;
        if (bulletContainerView3 != null) {
            bulletContainerView3.addLifeCycleListener(new IBulletLifeCycle.Base() { // from class: X.16bE
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewCreate() {
                    super.onBulletViewCreate();
                    this.a.getClass();
                    C535900KtF.LIZ("BulletRelationAuthService", "onBulletViewCreate");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadStart(uri, iBulletContainer);
                    BulletContainerView bulletContainerView4 = this.a.LIZ;
                    if (bulletContainerView4 != null) {
                        bulletContainerView4.dispatchShowLoading();
                    }
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadStart uri=");
                    sb.append(uri);
                    C535900KtF.LIZ("BulletRelationAuthService", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadUriSuccess uri=");
                    sb.append(uri);
                    C535900KtF.LIZ("BulletRelationAuthService", StringBuilderCache.release(sb));
                }
            });
        }
        try {
            Uri.Builder builderAppendQueryParameter = Uri.parse(request.LJ).buildUpon().appendQueryParameter("use_xbridge3", ProfileManager.VERSION).appendQueryParameter("hybrid_sdk_version", "bullet").appendQueryParameter("use_bdx", ProfileManager.VERSION).appendQueryParameter("show_loading", ProfileManager.VERSION).appendQueryParameter("clientKey", request.LIZ).appendQueryParameter("scopes", CollectionsKt___CollectionsKt.joinToString$default(request.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)).appendQueryParameter("authId", request.LIZJ).appendQueryParameter("certType", String.valueOf(request.LIZLLL));
            HashMap<String, String> map = request.LJFF;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            Uri uriBuild = builderAppendQueryParameter.build();
            if (Intrinsics.areEqual(uriBuild.getQueryParameter("open_show_nav_bar"), ProfileManager.VERSION)) {
                DuxButtonTitleBar duxButtonTitleBar = (DuxButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.slf);
                duxButtonTitleBar.setVisibility(0);
                duxButtonTitleBar.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.15eC
                    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                    public final void onEndBtnClick(View view) {
                    }

                    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                    public final void onBackClick(View view) {
                        listener.onCancel();
                    }
                });
            }
            BulletContainerView bulletContainerView4 = this.LIZ;
            if (bulletContainerView4 != null) {
                Intrinsics.checkNotNull(uriBuild);
                IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView4, uriBuild, null, null, 6, null);
            }
            RelationAuthManager value = RelationAuthManager.LIZJ.getValue();
            String authId = request.LIZJ;
            value.getClass();
            Intrinsics.checkNotNullParameter(authId, "authId");
            ((HashMap) value.LIZIZ.getValue()).put(authId, listener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.bul46", "inv", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL("BulletRelationAuthService", e);
            listener.onFail(-1, "schema解析错误");
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
