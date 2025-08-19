package X;

import com.bytedance.android.live.browser.jsbridge.base.GcpLoadPerfFinishLoadWithErrorResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411530mj6 extends AbstractC1411520mj5<C1411540mj7, GcpLoadPerfFinishLoadWithErrorResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCPFmpMonitorService gameCPFmpMonitorService;
        C1411540mj7 params = (C1411540mj7) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (gameCPFmpMonitorService = iHostGameCP.getGameCPFmpMonitorService()) != null) {
            gameCPFmpMonitorService.stopFmpTrack(String.valueOf(params.LIZIZ()), String.valueOf(params.LIZ()));
        }
        GcpLoadPerfFinishLoadWithErrorResultModel gcpLoadPerfFinishLoadWithErrorResultModel = new GcpLoadPerfFinishLoadWithErrorResultModel();
        gcpLoadPerfFinishLoadWithErrorResultModel.LIZ(GcpLoadPerfFinishLoadWithErrorResultModel.Code.Success);
        finishWithResult(gcpLoadPerfFinishLoadWithErrorResultModel);
    }
}
