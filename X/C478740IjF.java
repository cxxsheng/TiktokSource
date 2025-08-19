package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478740IjF {
    @JvmStatic
    public static C478750IjG LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String phonenumberlistPm = JSONObjectProtectorUtils.getString(jSONObject, "phone_number_list");
        Intrinsics.checkNotNullExpressionValue(phonenumberlistPm, "phonenumberlistPm");
        if (phonenumberlistPm.length() == 0) {
            throw new RespParamError("server data:phone_number_list is empty!");
        }
        return new C478750IjG(new C478760IjH(phonenumberlistPm, jSONObject), json);
    }
}
