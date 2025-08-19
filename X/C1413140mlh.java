package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.RegisterLiveLifeMsgCenterResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413140mlh extends AbstractC1412600mkp<C1412510mkg, RegisterLiveLifeMsgCenterResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        RegisterLiveLifeMsgCenterResultModel.Code code;
        int iHashCode;
        C1412510mkg params = (C1412510mkg) obj;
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
        int iRegisterLiveLifeMsgCenter = iHostLiveLocalLife.registerLiveLifeMsgCenter(strLIZ, jsonObjectLIZIZ, new ALambdaS993S0100000_4(context, 1));
        RegisterLiveLifeMsgCenterResultModel registerLiveLifeMsgCenterResultModel = new RegisterLiveLifeMsgCenterResultModel();
        if (iRegisterLiveLifeMsgCenter == 1) {
            code = RegisterLiveLifeMsgCenterResultModel.Code.Success;
        } else {
            code = RegisterLiveLifeMsgCenterResultModel.Code.Failed;
        }
        registerLiveLifeMsgCenterResultModel.LIZ(code);
        registerLiveLifeMsgCenterResultModel.LIZIZ(null);
        finishWithResult(registerLiveLifeMsgCenterResultModel);
    }
}
