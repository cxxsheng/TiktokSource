package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.025l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5738025l {
    public static void LIZ(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("token_find_time", jSONObject, "com.ss.android.ugc.aweme.backflow.UgCommandTimeReporter", "com.ss.android.ugc.aweme.backflow.UgCommandTimeReporter", "mob", "(Ljava/util/Map;)V", "0");
    }
}
