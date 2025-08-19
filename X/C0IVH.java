package X;

import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IVH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVH {
    public final String LIZ;
    public final String LIZIZ;

    public C0IVH(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        Intrinsics.checkNotNullExpressionValue(strOptString, "json.optString(\"path\")");
        this.LIZ = strOptString;
        String strOptString2 = json.optString("minVersion");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "json.optString(\"minVersion\")");
        this.LIZIZ = strOptString2;
    }
}
