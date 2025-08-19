package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.CommunityOpenAnchorInteractPluginLynxContainerResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDP extends C0Q02<C0PDQ, CommunityOpenAnchorInteractPluginLynxContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PDQ params = (C0PDQ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C0PDT c0pdt = new C0PDT();
        c0pdt.LJ(params.LIZ());
        c0pdt.LJIIIIZZ(params.LJ());
        c0pdt.LJII(params.LIZLLL());
        c0pdt.LJI(params.LIZJ());
        c0pdt.LJFF(params.LIZIZ());
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && iBroadcastService.startLynxPlugin(c0pdt)) {
            CommunityOpenAnchorInteractPluginLynxContainerResultModel communityOpenAnchorInteractPluginLynxContainerResultModel = new CommunityOpenAnchorInteractPluginLynxContainerResultModel();
            communityOpenAnchorInteractPluginLynxContainerResultModel.LIZ(CommunityOpenAnchorInteractPluginLynxContainerResultModel.Code.Success);
            finishWithResult(communityOpenAnchorInteractPluginLynxContainerResultModel);
        } else {
            CommunityOpenAnchorInteractPluginLynxContainerResultModel communityOpenAnchorInteractPluginLynxContainerResultModel2 = new CommunityOpenAnchorInteractPluginLynxContainerResultModel();
            communityOpenAnchorInteractPluginLynxContainerResultModel2.LIZ(CommunityOpenAnchorInteractPluginLynxContainerResultModel.Code.Failed);
            finishWithResult(communityOpenAnchorInteractPluginLynxContainerResultModel2);
        }
    }
}
