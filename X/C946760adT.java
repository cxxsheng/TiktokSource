package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0adT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946760adT {
    public static final void LIZ(JSONObject jSONObject, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            LIZIZ(jSONObject, next, jsonObject.opt(next));
        }
    }

    public static final void LIZIZ(JSONObject jSONObject, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return;
        }
        try {
            jSONObject.put(key, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.tra2.api.rev18", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C21223317um.LIZJ(4, "RevenueMonitorJsonException", message, null);
        }
    }
}
