package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19645611mt extends AbstractC1409420mfh<C19645711mu, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C19645711mu params = (C19645711mu) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(params.LIZ(), Boolean.TRUE)) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.f(context.getContext());
                return;
            }
            return;
        }
        ILiveFloatViewService liveFloatViewService = HostProxy.getHostService().getLiveService().getLiveFloatViewService();
        if (liveFloatViewService == null) {
            return;
        }
        liveFloatViewService.stopFloatView();
    }
}
