package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450901iS {
    public static final Map<String, String> LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new LinkedHashMap();
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.optJSONObject(next) != null) {
                try {
                    Map<String, String> mapLIZ = LIZ(jSONObject.optJSONObject(next));
                    Intrinsics.checkNotNull(mapLIZ);
                    map.putAll(mapLIZ);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ham.uti.jso21", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                    e.getMessage();
                }
            } else {
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }
}
