package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.UnRegisterLiveLifeMsgCenterResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413130mlg extends AbstractC1412630mks<C1412520mkh, UnRegisterLiveLifeMsgCenterResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        UnRegisterLiveLifeMsgCenterResultModel.Code code;
        int iHashCode;
        C1412520mkh params = (C1412520mkh) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class);
        String strLIZ = params.LIZ();
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        if (jsonObjectLIZIZ != null) {
            View hybridView = context.getHybridView();
            if (hybridView != null) {
                iHashCode = hybridView.hashCode();
            } else {
                iHashCode = 0;
            }
            jsonObjectLIZIZ.addProperty("containerID", String.valueOf(iHashCode));
        } else {
            jsonObjectLIZIZ = null;
        }
        int iUnRegisterLiveLifeMsgCenter = iHostLiveLocalLife.unRegisterLiveLifeMsgCenter(strLIZ, jsonObjectLIZIZ, new ALambdaS993S0100000_4(context, 2));
        UnRegisterLiveLifeMsgCenterResultModel unRegisterLiveLifeMsgCenterResultModel = new UnRegisterLiveLifeMsgCenterResultModel();
        if (iUnRegisterLiveLifeMsgCenter == 1) {
            code = UnRegisterLiveLifeMsgCenterResultModel.Code.Success;
        } else {
            code = UnRegisterLiveLifeMsgCenterResultModel.Code.Failed;
        }
        unRegisterLiveLifeMsgCenterResultModel.LIZ(code);
        finishWithResult(unRegisterLiveLifeMsgCenterResultModel);
    }
}
