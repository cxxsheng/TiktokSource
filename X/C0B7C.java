package X;

import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.base.AbsReportLinkmicStatusMethod;
import com.bytedance.android.live.browser.jsbridge.base.ReportLinkmicStatusParamModel;
import com.bytedance.android.live.browser.jsbridge.base.ReportLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B7C, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B7C extends AbsReportLinkmicStatusMethod<ReportLinkmicStatusParamModel, ReportLinkmicStatusResultModel> {
    public static JsonObject LJIIIIZZ(JsonObject jsonObject) {
        JsonObject asJsonObject = null;
        try {
            JsonElement jsonElement = jsonObject.get("info");
            if (jsonElement == null) {
                return null;
            }
            asJsonObject = jsonElement.getAsJsonObject();
            return asJsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.j.met.dyn41", "safgjob", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("reportLinkmicStatus", e);
            return asJsonObject;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int iIntValue;
        String asString;
        ReportLinkmicStatusParamModel params = (ReportLinkmicStatusParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer reportType = params.getReportType();
        if (reportType != null) {
            iIntValue = reportType.intValue();
        } else {
            iIntValue = 0;
        }
        JsonObject reportInfo = params.getReportInfo();
        if (reportInfo != null) {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    JsonElement jsonElement = reportInfo.get("tag");
                    if (jsonElement != null) {
                        jsonElement.getAsString();
                    }
                    JsonObject jsonObjectLJIIIIZZ = LJIIIIZZ(reportInfo);
                    if (jsonObjectLJIIIIZZ == null) {
                        jsonObjectLJIIIIZZ = new JsonObject();
                    }
                    jsonObjectLJIIIIZZ.toString();
                    return;
                }
                return;
            }
            JsonElement jsonElement2 = reportInfo.get("eventName");
            if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                asString = "";
            }
            JsonObject jsonObjectLJIIIIZZ2 = LJIIIIZZ(reportInfo);
            if (jsonObjectLJIIIIZZ2 == null) {
                jsonObjectLJIIIIZZ2 = new JsonObject();
            }
            if (TextUtils.isEmpty(asString)) {
                ALogger.e("reportEventDataFail", params.toString());
                return;
            }
            Map<String, String> map = (Map) GsonProtectorUtils.fromJson(C0E5W.LIZJ, jsonObjectLJIIIIZZ2.toString(), new TypeToken<Map<String, ? extends String>>() { // from class: X.01jj
            }.getType());
            Intrinsics.checkNotNull(map);
            MiddlewareLiveLogger.inst().sendLog(asString, map, new Object[0]);
        }
    }
}
