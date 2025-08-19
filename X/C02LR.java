package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02LR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LR {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;

    public C02LR(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = new ArrayList();
        String strOptString = json.optString("type");
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"type\")");
        this.LIZ = strOptString;
        String strOptString2 = json.optString("key");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(\"key\")");
        this.LIZIZ = strOptString2;
        String strOptString3 = json.optString("operator");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "json.optString(\"operator\")");
        this.LIZJ = strOptString3;
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("value");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString4 = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(strOptString4, "valueArr.optString(i)");
                arrayList.add(strOptString4);
            }
            this.LIZLLL = arrayList;
        }
    }
}
