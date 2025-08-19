package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479950IlC {
    @JvmStatic
    public static C479980IlF LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        String versionPm = JSONObjectProtectorUtils.getString(json, "version");
        Intrinsics.checkNotNullExpressionValue(versionPm, "versionPm");
        if (versionPm.length() == 0) {
            throw new RespParamError("server data:version is empty!");
        }
        C479980IlF c479980IlF = new C479980IlF(versionPm, json);
        if (json.has("has_audit")) {
            JSONObjectProtectorUtils.getLong(json, "has_audit");
        }
        c479980IlF.LIZIZ = json.optString("tag", null);
        return c479980IlF;
    }
}
