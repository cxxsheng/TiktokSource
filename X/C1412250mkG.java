package X;

import com.bytedance.android.live.browser.jsbridge.base.GcpLoadPerfAddExtraParamsResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPFmpMonitorService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412250mkG extends AbstractC1412240mkF<C1412260mkH, GcpLoadPerfAddExtraParamsResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IGameCPFmpMonitorService gameCPFmpMonitorService;
        Set<String> setKeySet;
        String string;
        JsonElement jsonElement;
        C1412260mkH params = (C1412260mkH) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null) {
            gameCPFmpMonitorService = iHostGameCP.getGameCPFmpMonitorService();
        } else {
            gameCPFmpMonitorService = null;
        }
        JsonObject jsonObjectLIZ = params.LIZ();
        if (jsonObjectLIZ != null && (setKeySet = jsonObjectLIZ.keySet()) != null) {
            for (String str : setKeySet) {
                if (gameCPFmpMonitorService != null) {
                    String strValueOf = String.valueOf(params.LIZIZ());
                    Intrinsics.checkNotNull(str);
                    JsonObject jsonObjectLIZ2 = params.LIZ();
                    if (jsonObjectLIZ2 != null && (jsonElement = jsonObjectLIZ2.get(str)) != null) {
                        string = jsonElement.toString();
                    } else {
                        string = null;
                    }
                    gameCPFmpMonitorService.addTrackExtra(strValueOf, str, string);
                }
            }
        }
        GcpLoadPerfAddExtraParamsResultModel gcpLoadPerfAddExtraParamsResultModel = new GcpLoadPerfAddExtraParamsResultModel();
        gcpLoadPerfAddExtraParamsResultModel.LIZ(GcpLoadPerfAddExtraParamsResultModel.Code.Success);
        finishWithResult(gcpLoadPerfAddExtraParamsResultModel);
    }
}
