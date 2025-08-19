package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ijw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479170Ijw {
    @JvmStatic
    public static C479190Ijy LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        long j = JSONObjectProtectorUtils.getLong(json, "err_no");
        String errtipsPm = JSONObjectProtectorUtils.getString(json, "err_tips");
        Intrinsics.checkNotNullExpressionValue(errtipsPm, "errtipsPm");
        if (errtipsPm.length() == 0) {
            throw new RespParamError("server data:err_tips is empty!");
        }
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        C479180Ijx c479180Ijx = new C479180Ijx(jSONObject);
        c479180Ijx.LIZ = jSONObject.optString(MiPushMessage.KEY_TITLE, null);
        c479180Ijx.LIZIZ = jSONObject.optString(MiPushMessage.KEY_DESC, null);
        c479180Ijx.LIZJ = jSONObject.optString("share_extra", null);
        C479190Ijy c479190Ijy = new C479190Ijy(j, errtipsPm, c479180Ijx, json);
        json.optString("message", null);
        return c479190Ijy;
    }
}
