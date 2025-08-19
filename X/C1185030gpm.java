package X;

import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185030gpm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ambient_result_bg_recycled", params, "com.ss.android.ugc.aweme.search.op.utils.SearchReporter", "com.ss.android.ugc.aweme.search.op.utils.SearchReporter", "event", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZIZ(C1185040gpn monitor) throws JSONException {
        JSONObject jSONObjectLIZ;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        String str = monitor.LIZ;
        JSONObject jSONObjectLIZ2 = monitor.LIZIZ.LIZ();
        C874160YAx c874160YAx = monitor.LIZJ;
        JSONObject jSONObjectLIZ3 = null;
        if (c874160YAx != null) {
            jSONObjectLIZ = c874160YAx.LIZ();
        } else {
            jSONObjectLIZ = null;
        }
        C874160YAx c874160YAx2 = monitor.LIZLLL;
        if (c874160YAx2 != null) {
            jSONObjectLIZ3 = c874160YAx2.LIZ();
        }
        LIZJ(str, jSONObjectLIZ2, jSONObjectLIZ, jSONObjectLIZ3);
    }

    public static void LIZJ(String name, JSONObject category, JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        if (jSONObject != null && (itKeys2 = jSONObject.keys()) != null) {
            while (itKeys2.hasNext()) {
                String next = itKeys2.next();
                category.putOpt(next, jSONObject.get(next));
            }
        }
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next2 = itKeys.next();
                category.putOpt(next2, jSONObject2.get(next2));
            }
        }
        ApmAgent.monitorEvent(name, category, jSONObject, jSONObject2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(name, category, "com.ss.android.ugc.aweme.search.op.utils.SearchReporter", "com.ss.android.ugc.aweme.search.op.utils.SearchReporter", "monitor", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
    }
}
