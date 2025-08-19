package X;

import com.bytedance.android.livesdk.config.LIVE_CORE_PERFORMANCE_CALLBACK_LOG;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0Oiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631450Oiy {
    public final List<JSONObject> LIZ = new ArrayList();
    public final int LIZIZ = LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getRealCalTimes();

    public static Map LIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Integer> entry : LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getStreamList().entrySet()) {
            linkedHashMap.put(entry.getKey(), Double.valueOf(jSONObject.optDouble(entry.getKey())));
        }
        return linkedHashMap;
    }
}
