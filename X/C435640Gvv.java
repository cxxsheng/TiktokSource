package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0Gvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435640Gvv {
    public static JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 != null && jSONObject != null) {
            try {
                if (jSONObject.length() == 0) {
                    return jSONObject2;
                }
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.uti.JsonUtils", "mergeJson", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JsonConfigManager mergeJson error:");
                sb.append(th.toString());
                C21704119q8.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        return jSONObject;
    }
}
