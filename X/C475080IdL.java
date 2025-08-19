package X;

import com.bytedance.bdp.netapi.apt.strategy.service.ImageXCertificateApiModel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475080IdL {
    @JvmStatic
    public static ImageXCertificateApiModel LIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "data");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"data\")");
        ImageXCertificateApiModel.DataModel dataModel = new ImageXCertificateApiModel.DataModel(jSONObject);
        dataModel.accesskeyid = jSONObject.optString("access_key_id", null);
        dataModel.secretaccesskey = jSONObject.optString("secret_access_key", null);
        dataModel.serviceid = jSONObject.optString("service_id", null);
        dataModel.sessiontoken = jSONObject.optString("session_token", null);
        return new ImageXCertificateApiModel(dataModel, json);
    }
}
