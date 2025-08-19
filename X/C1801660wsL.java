package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801660wsL {
    @JvmStatic
    public static final List<C1801670wsM> LIZ(JSONArray array) {
        Intrinsics.checkNotNullParameter(array, "array");
        ArrayList arrayList = new ArrayList();
        int length = array.length();
        if (length <= 0) {
            return arrayList;
        }
        int i = 0;
        do {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(array, i);
            String strOptString = jSONObject.optString("type");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObject.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            arrayList.add(new C1801670wsM(strOptString, strOptString2, jSONObject.optInt("update_type")));
            i++;
        } while (i < length);
        return arrayList;
    }
}
