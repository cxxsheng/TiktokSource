package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C477070IgY {
    @JvmStatic
    public static C477080IgZ LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        C477080IgZ c477080IgZ = new C477080IgZ(json);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("user_award_info");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "it.getJSONObject(i1)");
                long j = JSONObjectProtectorUtils.getLong(jSONObject, "award_status");
                JSONObjectProtectorUtils.getLong(jSONObject, "award_type");
                arrayList.add(new C477090Iga(j, jSONObject));
            }
            c477080IgZ.LIZ = arrayList;
        }
        return c477080IgZ;
    }
}
