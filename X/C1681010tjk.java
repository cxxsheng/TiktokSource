package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681010tjk {
    @JvmStatic
    public static final void LIZ(String businessType, String eventType, String step, String str, String str2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(step, "step");
        ILiveCloudGameTraceMonitor cloudGameTraceMonitor = HostProxy.getHostService().getLiveService().getCloudGameTraceMonitor();
        if (cloudGameTraceMonitor != null) {
            cloudGameTraceMonitor.reportTraceEvent(businessType, eventType, step, str, str2, map, jSONObject, jSONObject2, jSONObject3);
        }
    }
}
