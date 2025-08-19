package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21321818Pl {
    public static C1F5X LIZ(JSONObject redirectRuleJSONObject) throws JSONException {
        C1F5X c1f5xLIZ;
        Intrinsics.checkNotNullParameter(redirectRuleJSONObject, "redirectRuleJSONObject");
        int iOptInt = redirectRuleJSONObject.optInt("ruleType");
        Object objOpt = redirectRuleJSONObject.opt("location");
        if (objOpt instanceof String) {
            return new C1F5X(Integer.valueOf(iOptInt), (String) objOpt, null, redirectRuleJSONObject);
        }
        if (objOpt instanceof JSONObject) {
            Integer numValueOf = Integer.valueOf(iOptInt);
            ArrayList arrayList = new ArrayList();
            C1F5X c1f5xLIZ2 = LIZ((JSONObject) objOpt);
            if (c1f5xLIZ2 != null) {
                arrayList.add(c1f5xLIZ2);
            }
            return new C1F5X(numValueOf, null, arrayList, redirectRuleJSONObject);
        }
        if (!(objOpt instanceof JSONArray)) {
            return null;
        }
        Integer numValueOf2 = Integer.valueOf(iOptInt);
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArray = (JSONArray) objOpt;
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (obj instanceof String) {
                arrayList2.add(new C1F5X(Integer.valueOf(iOptInt), (String) obj, null, redirectRuleJSONObject));
            } else if ((obj instanceof JSONObject) && (c1f5xLIZ = LIZ((JSONObject) obj)) != null) {
                arrayList2.add(c1f5xLIZ);
            }
        }
        return new C1F5X(numValueOf2, null, arrayList2, redirectRuleJSONObject);
    }
}
