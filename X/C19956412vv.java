package X;

import com.ss.ugc.clientai.core.api.SmartInputData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19956412vv {
    public static final Object LIZ(String str, SmartInputData smartInputData) {
        JSONObject jSONObject;
        Object obj;
        float[] fArr;
        Intrinsics.checkNotNullParameter(smartInputData, "<this>");
        if (Intrinsics.areEqual(str, "inputParams") && (fArr = smartInputData.LJFF) != null) {
            return fArr;
        }
        Map<String, Object> map = smartInputData.LIZLLL;
        if (map == null || (obj = map.get(str)) == null) {
            Object obj2 = smartInputData.LJII;
            if (!(obj2 instanceof JSONObject) || (jSONObject = (JSONObject) obj2) == null) {
                return null;
            }
            return jSONObject.opt(str);
        }
        return obj;
    }
}
