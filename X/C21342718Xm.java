package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342718Xm {
    public static C21342618Xl LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("url");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"url\")");
        String strOptString2 = jSONObject.optString("uri");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"uri\")");
        return new C21342618Xl(strOptString, strOptString2);
    }
}
