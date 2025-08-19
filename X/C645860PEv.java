package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0PEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645860PEv {
    public static JSONObject LIZ(String id) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
            if (!(c1627510sLSLJFF instanceof C19617511iM)) {
                c1627510sLSLJFF = null;
            }
            C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
            if (c19617511iM != null) {
                jSONObject = c19617511iM.s;
            } else {
                jSONObject = null;
            }
            return LIZIZ(jSONObject, new Regex(id));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.uti.GameDetailJsonUtil", "findGameDetailNodeData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static JSONObject LIZIZ(JSONObject jSONObject, Regex regex) {
        JSONObject jSONObjectLIZIZ;
        if (jSONObject != null && jSONObject.length() != 0) {
            String strOptString = jSONObject.optString("id");
            Intrinsics.checkNotNull(strOptString);
            if (regex.matches(strOptString)) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if ((jSONArrayOptJSONArray.get(i) instanceof JSONObject) && (jSONObjectLIZIZ = LIZIZ((JSONObject) jSONArrayOptJSONArray.get(i), regex)) != null) {
                        return jSONObjectLIZIZ;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
