package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.13EH, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EH implements C13DN {
    public static C13EG LIZ;
    public static final C13EH LIZIZ = new C13EH();

    @Override // X.C13DN
    public final void getGroupName() {
    }

    @Override // X.C13DN
    public final JSONObject LIZ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13EG c13eg = LIZ;
        if (jSONObject != null && c13eg != null) {
            String strOptString = jSONObject.optString("item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"item_id\")");
            return c13eg.LIZLLL(featureName, strOptString);
        }
        return null;
    }

    @Override // X.C13DN
    public final String LIZIZ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13EG c13eg = LIZ;
        if (jSONObject != null && c13eg != null) {
            String strOptString = jSONObject.optString("item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"item_id\")");
            return c13eg.LIZIZ(featureName, strOptString);
        }
        return null;
    }

    @Override // X.C13DN
    public final float LIZJ(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13EG c13eg = LIZ;
        if (jSONObject != null && c13eg != null) {
            String strOptString = jSONObject.optString("item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"item_id\")");
            return c13eg.LJIIIIZZ(featureName, strOptString);
        }
        return -1.0f;
    }

    @Override // X.C13DN
    public final JSONArray LIZLLL(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13EG c13eg = LIZ;
        if (jSONObject != null && c13eg != null) {
            String strOptString = jSONObject.optString("item_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(\"item_id\")");
            return c13eg.LJ(featureName, strOptString);
        }
        return null;
    }
}
