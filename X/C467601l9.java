package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C467601l9 {
    public static final void LIZ(String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (str != null && str.length() != 0) {
            try {
                Object objFromJson = GsonProtectorUtils.fromJson(GsonUtil.LIZ(), str, new TypeToken<Map<String, ? extends String>>() { // from class: X.01l8
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.jso9", "apbstr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ext5.jso9", "apbstr", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2);
            }
        }
    }

    public static final void LIZIZ(String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null || str2 == null) {
            return;
        }
        try {
            if (jSONObject.opt(str) != null) {
                return;
            }
            jSONObject.put(str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.jso9", "puifnot1exi1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
