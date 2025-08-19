package X;

import com.bytedance.android.annie.bridge.method.abs.GetCurrentTimeResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646130PFw extends AbstractC667120PzP<JsonObject, GetCurrentTimeResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0PFx] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        long jLIZ = C604002Hb.LIZ();
        if (jLIZ != 0) {
            GetCurrentTimeResultModel getCurrentTimeResultModel = new GetCurrentTimeResultModel();
            getCurrentTimeResultModel.LIZ(GetCurrentTimeResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.0PFx

                @SerializedName("currentTime")
                public Number LIZ;

                public final void LIZ(Number number) {
                    this.LIZ = number;
                }
            };
            r1.LIZ(Long.valueOf(jLIZ));
            getCurrentTimeResultModel.LIZIZ(r1);
            finishWithResult(getCurrentTimeResultModel);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        finishWithRawResult(jSONObject);
    }
}
