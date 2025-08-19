package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643411mX {
    public static final String LIZIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String strOptString = jSONObject.optString("class");
        if (strOptString == null) {
            return "";
        }
        return strOptString;
    }

    public static final String LIZJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String strOptString = jSONObject.optString("id");
        if (strOptString == null) {
            return "";
        }
        return strOptString;
    }

    public static final List<JSONObject> LIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null) {
            return LIZLLL(jSONArrayOptJSONArray);
        }
        return null;
    }

    public static final List<JSONObject> LIZLLL(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList(16);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
            arrayList.add(jSONObjectOptJSONObject);
        }
        return arrayList;
    }
}
