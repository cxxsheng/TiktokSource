package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.jsbridge.methods.GetPushOpenTypeResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PGC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PGC extends C0Q0P<JsonObject, GetPushOpenTypeResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0PGB] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Pair<Integer, String> livePushOpenType;
        Integer first;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iMiddlewareHostBusiness == null || (livePushOpenType = iMiddlewareHostBusiness.getLivePushOpenType()) == null || ((first = livePushOpenType.getFirst()) != null && first.intValue() == -1)) {
            finishWithFailure();
            return;
        }
        GetPushOpenTypeResultModel getPushOpenTypeResultModel = new GetPushOpenTypeResultModel();
        getPushOpenTypeResultModel.LIZ(GetPushOpenTypeResultModel.Code.Success);
        ?? r1 = new Object() { // from class: X.0PGB

            @SerializedName("type")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r1.LIZ(livePushOpenType.getFirst());
        getPushOpenTypeResultModel.LIZIZ(r1);
        finishWithResult(getPushOpenTypeResultModel);
    }
}
