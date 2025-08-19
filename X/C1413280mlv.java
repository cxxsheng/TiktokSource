package X;

import android.view.View;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livesdk.jsbridge.methods.PostLiveLifeMsgResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413280mlv extends AbstractC1412590mko<C1413290mlw, PostLiveLifeMsgResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0mlx] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        PostLiveLifeMsgResultModel.Code code;
        int iHashCode;
        C1413290mlw params = (C1413290mlw) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class);
        String strLIZ = params.LIZ();
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        Integer numValueOf = null;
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
        JsonObject jsonObjectPostMsg = iHostLiveLocalLife.postMsg(strLIZ, jsonObjectLIZIZ, params.LIZJ(), new ALambdaS993S0100000_4(context, 0));
        JsonElement jsonElement = jsonObjectPostMsg.get("status");
        if (jsonElement != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        }
        PostLiveLifeMsgResultModel postLiveLifeMsgResultModel = new PostLiveLifeMsgResultModel();
        if (numValueOf != null && numValueOf.intValue() == 1) {
            code = PostLiveLifeMsgResultModel.Code.Success;
        } else {
            code = PostLiveLifeMsgResultModel.Code.Failed;
        }
        postLiveLifeMsgResultModel.LIZ(code);
        ?? r1 = new Object() { // from class: X.0mlx

            @SerializedName("data")
            public Object LIZ;

            public final void LIZ(JsonElement jsonElement2) {
                this.LIZ = jsonElement2;
            }
        };
        r1.LIZ(jsonObjectPostMsg.get("data"));
        postLiveLifeMsgResultModel.LIZIZ(r1);
        finishWithResult(postLiveLifeMsgResultModel);
    }
}
