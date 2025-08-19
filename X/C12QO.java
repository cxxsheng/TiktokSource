package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12QO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JSONObject jSONObject) {
        WorldTechMonitor.putCommonParams(jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.hamlet.impl.world.WorldMonitor", "com.ss.android.ugc.aweme.hamlet.impl.world.WorldMonitor", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZIZ(Integer num, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            jSONObject.put("error_code", num.intValue());
        }
        jSONObject.put("error_msg", errorMsg);
        jSONObject.put("is_success", 0);
        synchronized (C12QP.LIZ) {
            Object obj = ((LinkedHashMap) C12QP.LIZIZ).get("enter_type");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
        }
        if (str == null) {
            str = "";
        }
        jSONObject.put("enter_type", str);
        LIZ("hamlet_world_enter_result", jSONObject);
    }
}
