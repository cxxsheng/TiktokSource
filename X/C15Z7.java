package X;

import com.bytedance.android.ec.core.monitor.process.ProcessDomain;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15Z7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15Z7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ProcessDomain processDomain) {
        if (C0UIC.LIZ[processDomain.ordinal()] == 1) {
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static void LIZIZ(ProcessDomain processDomain, String actionName, String str) {
        Intrinsics.checkNotNullParameter(processDomain, "processDomain");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            LIZ(processDomain);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", "rate");
            jSONObject.put("page_name", "开播页");
            jSONObject.put("action_name", actionName);
            jSONObject.put("action_code", (Object) null);
            jSONObject.put("message", str);
            jSONObject.put("rate_type", "failed");
            iECMonitorService.monitorEvent("ec_full_live_process_monitor", jSONObject, null, null);
        }
    }

    public static void LIZJ(ProcessDomain processDomain, String pageName, String actionName) {
        Intrinsics.checkNotNullParameter(processDomain, "processDomain");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            LIZ(processDomain);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_type", "rate");
            jSONObject.put("page_name", pageName);
            jSONObject.put("action_name", actionName);
            jSONObject.put("rate_type", "start");
            iECMonitorService.monitorEvent("ec_full_live_process_monitor", jSONObject, null, null);
        }
    }

    public static void LIZLLL(ProcessDomain processDomain, String actionName, long j, JSONObject jSONObject, int i) throws JSONException {
        if ((i & 32) != 0) {
            jSONObject = null;
        }
        Intrinsics.checkNotNullParameter(processDomain, "processDomain");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            LIZ(processDomain);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event_type", "rate");
            jSONObject2.put("page_name", "开播页");
            jSONObject2.put("action_name", actionName);
            jSONObject2.put("rate_type", "success");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("duration", j);
            iECMonitorService.monitorEvent("ec_full_live_process_monitor", jSONObject2, jSONObject3, jSONObject);
        }
    }
}
