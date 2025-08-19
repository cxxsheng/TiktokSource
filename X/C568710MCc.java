package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568710MCc {
    public static void LIZ(Integer num, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("queryType", num);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("empty_result", "empty list");
        JSONObject jSONObject3 = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", ");
        sb.append(jSONObject);
        sb.append(',');
        sb.append(jSONObject2);
        CrashlyticsWrapper.log(3, "RelationListEmptyMonitor", StringBuilderCache.release(sb));
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
