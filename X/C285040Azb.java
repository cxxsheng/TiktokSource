package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Azb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285040Azb {
    public static final JSONObject LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            if (C285050Azc.LIZ == null) {
                C285050Azc.LIZ = new Gson();
            }
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C285050Azc.LIZ, obj);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "{\n//        JSONObject(G…til.getGson(),this)\n    }");
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.t.for43", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
