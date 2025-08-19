package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.CommunityCloseAnchorInteractPluginLynxContainerResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDO extends C0Q00<C0PDS, CommunityCloseAnchorInteractPluginLynxContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PDS params = (C0PDS) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C0PDT c0pdt = new C0PDT();
        c0pdt.LJ(params.LIZ());
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && iBroadcastService.closeLynxPlugin(c0pdt)) {
            CommunityCloseAnchorInteractPluginLynxContainerResultModel communityCloseAnchorInteractPluginLynxContainerResultModel = new CommunityCloseAnchorInteractPluginLynxContainerResultModel();
            communityCloseAnchorInteractPluginLynxContainerResultModel.LIZ(CommunityCloseAnchorInteractPluginLynxContainerResultModel.Code.Success);
            finishWithResult(communityCloseAnchorInteractPluginLynxContainerResultModel);
        } else {
            CommunityCloseAnchorInteractPluginLynxContainerResultModel communityCloseAnchorInteractPluginLynxContainerResultModel2 = new CommunityCloseAnchorInteractPluginLynxContainerResultModel();
            communityCloseAnchorInteractPluginLynxContainerResultModel2.LIZ(CommunityCloseAnchorInteractPluginLynxContainerResultModel.Code.Failed);
            finishWithResult(communityCloseAnchorInteractPluginLynxContainerResultModel2);
        }
    }
}
