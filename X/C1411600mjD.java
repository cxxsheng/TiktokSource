package X;

import com.bytedance.android.live.browser.jsbridge.base.GcpLoadPerfLoadResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411600mjD extends AbstractC1411590mjC<C1411610mjE, GcpLoadPerfLoadResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCPFmpMonitorService gameCPFmpMonitorService;
        C1411610mjE params = (C1411610mjE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            gameCPFmpMonitorService = iHostGameCP.getGameCPFmpMonitorService();
        } else {
            gameCPFmpMonitorService = null;
        }
        if (Intrinsics.areEqual(params.LIZ(), "begin")) {
            if (gameCPFmpMonitorService != null) {
                String strValueOf = String.valueOf(params.LIZJ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(params.LIZIZ());
                sb.append('_');
                sb.append(params.LIZ());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(params.LIZIZ());
                sb2.append("_duration");
                gameCPFmpMonitorService.markActionStart(strValueOf, strRelease, StringBuilderCache.release(sb2), Intrinsics.areEqual(params.LIZLLL(), Boolean.TRUE));
            }
        } else if (Intrinsics.areEqual(params.LIZ(), "end") && gameCPFmpMonitorService != null) {
            String strValueOf2 = String.valueOf(params.LIZJ());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(params.LIZIZ());
            sb3.append('_');
            sb3.append(params.LIZ());
            gameCPFmpMonitorService.markActionEnd(strValueOf2, StringBuilderCache.release(sb3));
        }
        GcpLoadPerfLoadResultModel gcpLoadPerfLoadResultModel = new GcpLoadPerfLoadResultModel();
        gcpLoadPerfLoadResultModel.LIZ(GcpLoadPerfLoadResultModel.Code.Success);
        finishWithResult(gcpLoadPerfLoadResultModel);
    }
}
