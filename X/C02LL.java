package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<Object> LIZLLL;

    public C02LL() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List<java.lang.Object>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public C02LL(JSONObject json) throws JSONException {
        ?? values;
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString("source");
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"source\")");
        String strOptString2 = json.optString("key");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(\"key\")");
        String strOptString3 = json.optString("operator");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(\"operator\")");
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("values");
        if (jSONArrayOptJSONArray == null) {
            values = CollectionsKt__CollectionsKt.emptyList();
        } else {
            values = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "this@toAnyList.get(i)");
                values.add(obj);
            }
        }
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZ = strOptString;
        this.LIZIZ = strOptString2;
        this.LIZJ = strOptString3;
        this.LIZLLL = values;
    }
}
