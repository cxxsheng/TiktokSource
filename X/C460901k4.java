package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01k4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C460901k4 {
    public static final void LIZ(JSONObject jSONObject, String key, Object obj) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(key, jSONArray);
                return;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key2 = entry.getKey();
                    LIZ(jSONObject2, String.valueOf(key2), entry.getValue());
                }
                jSONObject.put(key, jSONObject2);
                return;
            }
            jSONObject.put(key, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.tra2.uti.par39", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("TraceClientMonitor", e.getMessage());
        }
    }
}
