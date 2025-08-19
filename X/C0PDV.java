package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.CommunityUpdateAnchorInteractPluginLynxContainerResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDV extends C0Q04<C0PDW, CommunityUpdateAnchorInteractPluginLynxContainerResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PDW params = (C0PDW) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C0PDT c0pdt = new C0PDT();
        c0pdt.LJ(params.LIZ());
        c0pdt.LJI(params.LIZIZ());
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && iBroadcastService.updateLynxPlugin(c0pdt)) {
            CommunityUpdateAnchorInteractPluginLynxContainerResultModel communityUpdateAnchorInteractPluginLynxContainerResultModel = new CommunityUpdateAnchorInteractPluginLynxContainerResultModel();
            communityUpdateAnchorInteractPluginLynxContainerResultModel.LIZ(CommunityUpdateAnchorInteractPluginLynxContainerResultModel.Code.Success);
            finishWithResult(communityUpdateAnchorInteractPluginLynxContainerResultModel);
        } else {
            CommunityUpdateAnchorInteractPluginLynxContainerResultModel communityUpdateAnchorInteractPluginLynxContainerResultModel2 = new CommunityUpdateAnchorInteractPluginLynxContainerResultModel();
            communityUpdateAnchorInteractPluginLynxContainerResultModel2.LIZ(CommunityUpdateAnchorInteractPluginLynxContainerResultModel.Code.Failed);
            finishWithResult(communityUpdateAnchorInteractPluginLynxContainerResultModel2);
        }
    }
}
