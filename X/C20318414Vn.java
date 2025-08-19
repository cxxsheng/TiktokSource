package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSelectiveBarParams;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20318414Vn {
    public static UgcSelectiveBarParams LIZ(String json) {
        Object objCreateFailure;
        Map<String, Object> mapLIZ;
        Map<String, Object> mapLIZ2;
        Intrinsics.checkNotNullParameter(json, "json");
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject(json);
            int iOptInt = jSONObject.optInt("type");
            String strOptString = jSONObject.optString("default_name");
            String strOptString2 = jSONObject.optString("default_id");
            String strOptString3 = jSONObject.optString("navbar_title");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common_request_params");
            if (jSONObjectOptJSONObject != null) {
                mapLIZ = C396601Zh.LIZ(jSONObjectOptJSONObject);
            } else {
                mapLIZ = null;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("initial_request_params");
            if (jSONObjectOptJSONObject2 != null) {
                mapLIZ2 = C396601Zh.LIZ(jSONObjectOptJSONObject2);
            } else {
                mapLIZ2 = null;
            }
            objCreateFailure = new UgcSelectiveBarParams(Integer.valueOf(iOptInt), strOptString, strOptString2, strOptString3, mapLIZ, mapLIZ2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.mo.ugc7", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (UgcSelectiveBarParams) obj;
    }
}
