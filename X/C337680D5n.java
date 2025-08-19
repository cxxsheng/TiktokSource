package X;

import O.O;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337680D5n {
    public static void LIZ(long j, String type, String features, boolean z) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(features, "features");
        try {
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", type);
            jSONObject.put("duration", j);
            jSONObject.put("features", features);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("action_status", i);
            eCEventService.logV3("ecom_client_ai_feature_center_performance", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.cli2.cli27", "reportPerformanceApplog$ec_core_release", "org/json/JSONException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(O.C("reportPerformance failed, error = ", e.getMessage()));
        }
    }
}
