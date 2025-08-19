package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0lGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355210lGG {
    public static final boolean LIZ(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final long LIZIZ(Long l) {
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final void LIZJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null && jSONObject2.length() > 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                LIZLLL(jSONObject, next, jSONObject2.opt(next));
            }
        }
    }

    public static final void LIZLLL(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() != 0 && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.ut.ExtensionsKt", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }
}
