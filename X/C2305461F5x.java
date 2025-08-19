package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1F5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305461F5x {
    public static final C2305411F5s LIZ(JSONObject redirectRuleJSONObject) throws JSONException {
        C2305411F5s c2305411F5sLIZ;
        Intrinsics.checkNotNullParameter(redirectRuleJSONObject, "redirectRuleJSONObject");
        int i = 0;
        int iLJFF = C1F6D.LJFF(redirectRuleJSONObject, "ruleType", 0);
        Object defaultValue = 0;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object objOpt = redirectRuleJSONObject.opt("location");
        if (objOpt != null) {
            defaultValue = objOpt;
        }
        Intrinsics.checkNotNull(defaultValue);
        if (defaultValue instanceof String) {
            return new C2305411F5s(iLJFF, (String) defaultValue, null, redirectRuleJSONObject);
        }
        if (C1F6D.LJIIJJI(defaultValue)) {
            ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new C2305411F5s[0]);
            C2305411F5s c2305411F5sLIZ2 = LIZ((JSONObject) defaultValue);
            if (c2305411F5sLIZ2 != null) {
                C948920agx.LJIIJ(c2305411F5sLIZ2, arrayListLJIIJJI);
            }
            return new C2305411F5s(iLJFF, null, arrayListLJIIJJI, redirectRuleJSONObject);
        }
        if (!(defaultValue instanceof JSONArray)) {
            return null;
        }
        ArrayList arrayListLJIIJJI2 = C948920agx.LJIIJJI(new C2305411F5s[0]);
        JSONArray jsonArr = (JSONArray) defaultValue;
        while (true) {
            Intrinsics.checkNotNullParameter(jsonArr, "jsonArr");
            if (i < jsonArr.length()) {
                Object obj = jsonArr.get(i);
                if (obj != null) {
                    if (obj instanceof String) {
                        C948920agx.LJIIJ(new C2305411F5s(iLJFF, (String) obj, null, redirectRuleJSONObject), arrayListLJIIJJI2);
                    } else if (C1F6D.LJIIJJI(obj) && (c2305411F5sLIZ = LIZ((JSONObject) obj)) != null) {
                        C948920agx.LJIIJ(c2305411F5sLIZ, arrayListLJIIJJI2);
                    }
                }
                i++;
            } else {
                return new C2305411F5s(iLJFF, null, arrayListLJIIJJI2, redirectRuleJSONObject);
            }
        }
    }
}
