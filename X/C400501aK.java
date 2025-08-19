package X;

import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01aK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C400501aK {
    public static final HashMap<String, Object> LIZ(String str) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        HashMap<String, Object> map = new HashMap<>();
        try {
            objCreateFailure = JsonUtilKt.toJsonObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.ext14", "asMap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject2.get(next);
            if (!(obj instanceof JSONArray) && !(obj instanceof JSONObject)) {
                map.put(next, obj);
            }
        }
        return map;
    }
}
