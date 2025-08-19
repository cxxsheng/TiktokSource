package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0JOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495370JOa {
    @JvmStatic
    public static C495420JOf LIZ(JSONObject json) {
        JSONObject jSONObject;
        C495390JOc c495390JOc;
        Intrinsics.checkNotNullParameter(json, "json");
        C495420JOf c495420JOf = new C495420JOf(json);
        C0JOZ c0joz = null;
        JSONObject jSONObject2 = null;
        if (json.has("data")) {
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject3, "json.getJSONObject(\"data\")");
            C0JOZ c0joz2 = new C0JOZ(jSONObject3);
            c0joz2.LIZIZ = jSONObject3.optString("user_id", null);
            if (jSONObject3.has("word_list_csv")) {
                jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "word_list_csv");
            } else {
                jSONObject = null;
            }
            c0joz2.LIZJ = jSONObject;
            if (jSONObject3.has("app_id_list")) {
                JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "app_id_list");
                Intrinsics.checkNotNullExpressionValue(jSONObject4, "json.getJSONObject(\"app_id_list\")");
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject4, "test");
                Intrinsics.checkNotNullExpressionValue(jSONObject5, "json.getJSONObject(\"test\")");
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject5, "app_list");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                }
                c495390JOc = new C495390JOc(new C495380JOb(arrayList, jSONObject5), jSONObject4);
                if (jSONObject4.has("exempt")) {
                    final JSONObject jSONObject6 = JSONObjectProtectorUtils.getJSONObject(jSONObject4, "exempt");
                    Intrinsics.checkNotNullExpressionValue(jSONObject6, "json.getJSONObject(\"exempt\")");
                    new Object(jSONObject6) { // from class: X.0JOg
                        public static final /* synthetic */ int LIZ = 0;

                        {
                            Intrinsics.checkNotNullParameter(jSONObject6, "_rawJson_");
                        }
                    };
                    JSONArray jSONArrayOptJSONArray = jSONObject6.optJSONArray("app_list");
                    if (jSONArrayOptJSONArray != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            arrayList2.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2));
                        }
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObject6.optJSONArray("exempt_word_list");
                    if (jSONArrayOptJSONArray2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        int length3 = jSONArrayOptJSONArray2.length();
                        for (int i3 = 0; i3 < length3; i3++) {
                            arrayList3.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray2, i3));
                        }
                    }
                }
            } else {
                c495390JOc = null;
            }
            c0joz2.LIZLLL = c495390JOc;
            if (jSONObject3.has("diff_files")) {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "diff_files");
            }
            c0joz2.LJ = jSONObject2;
            c0joz = c0joz2;
        }
        c495420JOf.LIZ = c0joz;
        return c495420JOf;
    }
}
