package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228871C5i {
    @JvmStatic
    public static C2228891C5k LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "fileLists");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(i1)");
            long j = JSONObjectProtectorUtils.getLong(jSONObject2, "status");
            String messagePm = JSONObjectProtectorUtils.getString(jSONObject2, "message");
            Intrinsics.checkNotNullExpressionValue(messagePm, "messagePm");
            if (messagePm.length() == 0) {
                throw new RespParamError("server data:message is empty!");
            }
            C2228881C5j c2228881C5j = new C2228881C5j(j, messagePm, jSONObject2);
            c2228881C5j.LIZJ = jSONObject2.optString("fileName", null);
            c2228881C5j.LIZLLL = jSONObject2.optString("url", null);
            arrayList.add(c2228881C5j);
        }
        return new C2228891C5k(new C2228861C5h(arrayList, jSONObject), json);
    }
}
