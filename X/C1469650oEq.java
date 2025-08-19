package X;

import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469650oEq {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ != null) {
            return schemaInfoLIZ.LIZ();
        }
        return "";
    }

    public static final String LIZIZ(String str) {
        String strLJ;
        Intrinsics.checkNotNullParameter(str, "<this>");
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ == null || (strLJ = schemaInfoLIZ.LJ()) == null) {
            return "";
        }
        return strLJ;
    }

    public static final String LIZJ(String str) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(str, "<this>");
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ == null || (strLJFF = schemaInfoLIZ.LJFF()) == null) {
            return "";
        }
        return strLJFF;
    }

    public static final boolean LIZLLL(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        JSONObject jSONObject = SchemaInfo.LJIILL;
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(str);
        if (schemaInfoLIZ != null && Intrinsics.areEqual(schemaInfoLIZ.LJII.getValue(), "micro_app") && !Intrinsics.areEqual(schemaInfoLIZ.LIZ(), "null")) {
            return true;
        }
        return false;
    }
}
