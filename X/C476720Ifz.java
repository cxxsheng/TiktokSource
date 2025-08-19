package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ifz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C476720Ifz {
    @JvmStatic
    public static C476730Ig0 LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String identityinfoPm = JSONObjectProtectorUtils.getString(jSONObject, "identity_info");
        Intrinsics.checkNotNullExpressionValue(identityinfoPm, "identityinfoPm");
        if (identityinfoPm.length() == 0) {
            throw new RespParamError("server data:identity_info is empty!");
        }
        return new C476730Ig0(new C476740Ig1(identityinfoPm, jSONObject), json);
    }
}
