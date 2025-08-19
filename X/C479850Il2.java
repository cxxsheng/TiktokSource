package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Il2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479850Il2 {
    @JvmStatic
    public static C479860Il3 LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObjectProtectorUtils.getLong(json, "err_no");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String versionPm = JSONObjectProtectorUtils.getString(jSONObject, "version");
        Intrinsics.checkNotNullExpressionValue(versionPm, "versionPm");
        if (versionPm.length() == 0) {
            throw new RespParamError("server data:version is empty!");
        }
        C479860Il3 c479860Il3 = new C479860Il3(new C479870Il4(versionPm, JSONObjectProtectorUtils.getLong(jSONObject, "has_audit"), jSONObject), json);
        json.optString("err_msg", null);
        return c479860Il3;
    }
}
