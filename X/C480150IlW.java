package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480150IlW {
    @JvmStatic
    public static C480170IlY LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        C480170IlY c480170IlY = new C480170IlY(JSONObjectProtectorUtils.getLong(json, "err_no"), json);
        C480190Ila c480190Ila = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            String auditidPm = JSONObjectProtectorUtils.getString(jSONObject, "audit_id");
            Intrinsics.checkNotNullExpressionValue(auditidPm, "auditidPm");
            if (auditidPm.length() == 0) {
                throw new RespParamError("server data:audit_id is empty!");
            }
            c480190Ila = new C480190Ila(auditidPm, jSONObject);
        }
        c480170IlY.LIZIZ = c480190Ila;
        return c480170IlY;
    }
}
