package X;

import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027510cji {
    public static final boolean LIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final JSONObject LIZLLL(String str) {
        try {
            if (LIZ(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.liv727", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("json_format_error");
            return null;
        }
    }

    public static final void LIZIZ(JSONObject jSONObject, Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static final void LIZJ(JSONObject jSONObject, JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Iterator<String> itKeys = json.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject.put(next, json.optString(next));
        }
    }
}
