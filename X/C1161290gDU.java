package X;

import com.bytedance.apm.ApmAgent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161290gDU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String activityId, String tabId, String failType) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(failType, "failType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity_id", activityId);
        jSONObject.put("tab_id", tabId);
        jSONObject.put("open_result", i);
        jSONObject.put("fail_type", failType);
        ApmAgent.monitorEvent("back_to_page_jsb_result", jSONObject, new JSONObject(), new JSONObject());
    }
}
