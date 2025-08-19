package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454390Hl4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String op, String status, Map map, String str, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(status, "status");
        JSONObject jSONObjectPut = new JSONObject().put("op", op).put("status", status).put("detail", str).put("encrypted", z);
        if (map != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            for (String str2 : linkedHashMap.keySet()) {
                jSONObjectPut.put(str2, linkedHashMap.get(str2));
            }
        }
        C1866710yZG.LJI("im_biz_db_perf", jSONObjectPut);
    }
}
