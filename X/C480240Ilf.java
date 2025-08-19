package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ilf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480240Ilf {
    @JvmStatic
    public static C480250Ilg LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        C480250Ilg c480250Ilg = new C480250Ilg(json);
        if (json.has("err_no")) {
            JSONObjectProtectorUtils.getLong(json, "err_no");
        }
        C480260Ilh c480260Ilh = null;
        json.optString("err_tips", null);
        if (json.has("data")) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
            Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
            String signaturePm = JSONObjectProtectorUtils.getString(jSONObject, "signature");
            Intrinsics.checkNotNullExpressionValue(signaturePm, "signaturePm");
            if (signaturePm.length() == 0) {
                throw new RespParamError("server data:signature is empty!");
            }
            c480260Ilh = new C480260Ilh(signaturePm, jSONObject);
        }
        c480250Ilg.LIZ = c480260Ilh;
        return c480250Ilg;
    }
}
