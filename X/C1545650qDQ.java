package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545650qDQ {
    public final BulletWebViewClient LIZIZ() {
        IAdLandPageService.Companion.getClass();
        return C1550160qKh.LIZ().getWebViewClientDelegate();
    }

    public final ContextProviderFactory LIZ() {
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(AbsDownloadStatusChangeListener.class, new AbsDownloadStatusChangeListener() { // from class: X.0qka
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
        });
        contextProviderFactory.registerHolder(C0JXL.class, new C0JXL() { // from class: X.0cSc
            @Override // X.C0JXL
            public final void LIZ(Context context, AbstractC1023460cdB<Aweme, List<Aweme>> abstractC1023460cdB, Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                if (abstractC1023460cdB != null) {
                    C562600LvD.LIZ = abstractC1023460cdB;
                }
                bundle.putString("multi_title", bundle.getString("multi_title"));
                bundle.putBoolean("web_use_scale_anim", bundle.getBoolean("web_use_scale_anim", false));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            }
        });
        return contextProviderFactory;
    }
}
