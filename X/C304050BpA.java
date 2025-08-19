package X;

import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.base.UploadTraceMonitorResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0BpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304050BpA extends AbstractC304070BpC<C304060BpB, UploadTraceMonitorResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        boolean z;
        C304060BpB params = (C304060BpB) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        UploadTraceMonitorResultModel uploadTraceMonitorResultModel = new UploadTraceMonitorResultModel();
        String strLIZ = params.LIZ();
        int iIntValue = 0;
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            uploadTraceMonitorResultModel.LIZ(UploadTraceMonitorResultModel.Code.Failed);
            uploadTraceMonitorResultModel.LIZIZ("business type is null or blank");
            finishWithResult(uploadTraceMonitorResultModel);
            ALogger.e("UploadTraceMethod", "business type name is null or blank");
            return;
        }
        String strLJI = params.LJI();
        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
            String strLJFF = params.LJFF();
            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObjectLJ = params.LJ();
                if (jsonObjectLJ != null) {
                    for (Map.Entry<String, Object> entry : UtilsKt.LIZLLL(jsonObjectLJ).entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (!StringsKt__StringsKt.isBlank(key)) {
                            linkedHashMap.put(key, value);
                        }
                    }
                }
                JSONObject jSONObject = new JSONObject();
                JsonObject jsonObjectLIZLLL = params.LIZLLL();
                if (jsonObjectLIZLLL != null) {
                    for (Map.Entry<String, Object> entry2 : UtilsKt.LIZLLL(jsonObjectLIZLLL).entrySet()) {
                        String key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        if (!StringsKt__StringsKt.isBlank(key2)) {
                            jSONObject.put(key2, value2);
                        }
                    }
                }
                Integer numLIZIZ = params.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                }
                String strLIZJ = params.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                C936650aNA.LIZ(strLIZ, strLJI, strLJFF, iIntValue, strLIZJ, jSONObject, linkedHashMap);
                uploadTraceMonitorResultModel.LIZ(UploadTraceMonitorResultModel.Code.Success);
                finishWithResult(uploadTraceMonitorResultModel);
                return;
            }
            uploadTraceMonitorResultModel.LIZ(UploadTraceMonitorResultModel.Code.Failed);
            uploadTraceMonitorResultModel.LIZIZ("step is null or blank");
            finishWithResult(uploadTraceMonitorResultModel);
            ALogger.e("UploadTraceMethod", "step is null or blank");
            return;
        }
        uploadTraceMonitorResultModel.LIZ(UploadTraceMonitorResultModel.Code.Failed);
        uploadTraceMonitorResultModel.LIZIZ("trace name is null or blank");
        finishWithResult(uploadTraceMonitorResultModel);
        ALogger.e("UploadTraceMethod", "trace name is null or blank");
    }
}
