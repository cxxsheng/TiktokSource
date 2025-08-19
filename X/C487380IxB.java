package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487380IxB {
    @JvmStatic
    public static C487390IxC LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String sidPm = JSONObjectProtectorUtils.getString(jSONObject, "sid");
        Intrinsics.checkNotNullExpressionValue(sidPm, "sidPm");
        if (sidPm.length() == 0) {
            throw new RespParamError("server data:sid is empty!");
        }
        return new C487390IxC(new C487370IxA(sidPm, JSONObjectProtectorUtils.getLong(jSONObject, "expire_in"), jSONObject), json);
    }
}
