package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HT8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HT8 {
    public static volatile C0HT8 LIZJ;
    public final CopyOnWriteArraySet<String> LIZ = new CopyOnWriteArraySet<>();
    public final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static C0HT8 LIZ() {
        if (LIZJ == null) {
            synchronized (C0HT8.class) {
                if (LIZJ == null) {
                    LIZJ = new C0HT8();
                }
            }
        }
        return LIZJ;
    }

    public final JSONObject LIZIZ(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.LIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            if (z) {
                C0HT4 c0ht4 = C0HT5.LIZ;
                c0ht4.LIZIZ(jSONObject);
                c0ht4.LIZ(jSONObject);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.PerfFilterManager", "getPerfFiltersJson", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
