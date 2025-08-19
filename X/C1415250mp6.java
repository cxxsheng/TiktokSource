package X;

import com.bytedance.android.live.browser.jsbridge.base.GetMuteStatusResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415250mp6 extends AbstractC1414830moQ<JsonObject, GetMuteStatusResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0mp7] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean muteStatus = ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).getMuteStatus();
        GetMuteStatusResultModel getMuteStatusResultModel = new GetMuteStatusResultModel();
        getMuteStatusResultModel.LIZ(GetMuteStatusResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0mp7

            @SerializedName("isGlobalMute")
            public Boolean LIZ;

            public final void LIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        r1.LIZ(Boolean.valueOf(muteStatus));
        getMuteStatusResultModel.LIZIZ(r1);
        finishWithResult(getMuteStatusResultModel);
    }
}
