package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478780IjJ {
    @JvmStatic
    public static C478790IjK LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String purposePm = JSONObjectProtectorUtils.getString(jSONObject, "purpose");
        Intrinsics.checkNotNullExpressionValue(purposePm, "purposePm");
        if (purposePm.length() == 0) {
            throw new RespParamError("server data:purpose is empty!");
        }
        return new C478790IjK(new C478800IjL(purposePm, jSONObject), json);
    }
}
