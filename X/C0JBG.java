package X;

import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JBG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JBG {
    @JvmStatic
    public static C0JBH LIZ(JSONObject json) throws RespParamError {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        String appnamePm = JSONObjectProtectorUtils.getString(jSONObject, "app_name");
        Intrinsics.checkNotNullExpressionValue(appnamePm, "appnamePm");
        if (appnamePm.length() == 0) {
            throw new RespParamError("server data:app_name is empty!");
        }
        String iconPm = JSONObjectProtectorUtils.getString(jSONObject, "icon");
        Intrinsics.checkNotNullExpressionValue(iconPm, "iconPm");
        if (iconPm.length() == 0) {
            throw new RespParamError("server data:icon is empty!");
        }
        String scopenamePm = JSONObjectProtectorUtils.getString(jSONObject, "scope_name");
        Intrinsics.checkNotNullExpressionValue(scopenamePm, "scopenamePm");
        if (scopenamePm.length() == 0) {
            throw new RespParamError("server data:scope_name is empty!");
        }
        String corpnamePm = JSONObjectProtectorUtils.getString(jSONObject, "corp_name");
        Intrinsics.checkNotNullExpressionValue(corpnamePm, "corpnamePm");
        if (corpnamePm.length() == 0) {
            throw new RespParamError("server data:corp_name is empty!");
        }
        String corptypePm = JSONObjectProtectorUtils.getString(jSONObject, "corp_type");
        Intrinsics.checkNotNullExpressionValue(corptypePm, "corptypePm");
        if (corptypePm.length() == 0) {
            throw new RespParamError("server data:corp_type is empty!");
        }
        String corpcodePm = JSONObjectProtectorUtils.getString(jSONObject, "corp_code");
        Intrinsics.checkNotNullExpressionValue(corpcodePm, "corpcodePm");
        if (corpcodePm.length() == 0) {
            throw new RespParamError("server data:corp_code is empty!");
        }
        String apptypePm = JSONObjectProtectorUtils.getString(jSONObject, "app_type");
        Intrinsics.checkNotNullExpressionValue(apptypePm, "apptypePm");
        if (apptypePm.length() == 0) {
            throw new RespParamError("server data:app_type is empty!");
        }
        String licencePm = JSONObjectProtectorUtils.getString(jSONObject, "licence");
        Intrinsics.checkNotNullExpressionValue(licencePm, "licencePm");
        if (licencePm.length() == 0) {
            throw new RespParamError("server data:licence is empty!");
        }
        return new C0JBH(new C0JBE(appnamePm, iconPm, scopenamePm, jSONObject, corpnamePm, corptypePm, corpcodePm, apptypePm, licencePm), json);
    }
}
