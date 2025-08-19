package X;

import com.bytedance.framwork.core.monitor.MonitorUtils;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C635502Te {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String schema, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "render_done");
        jSONObject3.put("schema", schema);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject3.put(next, jSONObject.opt(next));
        }
        MonitorUtils.monitorEvent("search_bullet_preload_report", jSONObject3, jSONObject2, null);
    }
}
