package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2230301CAv extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C2230311CAw c2230311CAw = new C2230311CAw(apiInvokeInfo);
        final C2230321CAx c2230321CAx = (C2230321CAx) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (((MediaService) c2230321CAx.LIZ.getService(MediaService.class)).isGlobalFullScreen()) {
            BdpPool.runOnMain(new Runnable() { // from class: X.1CAu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppbrandViewWindowBase topNormalViewWindow;
                    BdpTitleBar titleBar;
                    C0J7S floatingCapsuleView;
                    if (((MediaService) c2230321CAx.LIZ.getService(MediaService.class)).isGlobalFullScreen() && (topNormalViewWindow = ((MiniAppViewService) c2230321CAx.LIZ.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null) {
                        C2230311CAw c2230311CAw2 = c2230311CAw;
                        AppbrandSinglePage currentPage = topNormalViewWindow.getCurrentPage();
                        if (currentPage != null && (titleBar = currentPage.getTitleBar()) != null && (floatingCapsuleView = titleBar.getFloatingCapsuleView()) != null) {
                            Boolean bool = c2230311CAw2.LIZ;
                            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.visible");
                            if (bool.booleanValue()) {
                                floatingCapsuleView.setVisibility(0);
                            }
                        }
                    }
                }
            });
        }
        TitleBarService titleBarService = (TitleBarService) c2230321CAx.LIZ.getService(TitleBarService.class);
        Boolean bool = c2230311CAw.LIZ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.visible");
        titleBarService.setMenuButtonVisibility(bool.booleanValue());
        c2230321CAx.callbackOk();
    }

    public AbstractC2230301CAv(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
