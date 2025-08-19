package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03BY, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BY {
    /* JADX WARN: Multi-variable type inference failed */
    public static final JSONObject LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "merge.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (obj instanceof String) {
                    string = (String) obj;
                } else {
                    string = null;
                }
                if (string == null) {
                    string = obj.toString();
                }
                LIZIZ(next, string, jSONObject);
            }
            Result.m1866constructorimpl(jSONObject);
            jSONObject3 = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.JSONUtilsKt", "mergeStrValueJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            jSONObject3 = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(jSONObject3) == null) {
            jSONObject = jSONObject3;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JSONObject LIZIZ(String key, Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObjectPut;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            jSONObjectPut = jSONObject;
        } else {
            try {
                jSONObjectPut = jSONObject.put(key, obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.JSONUtilsKt", "safelyPut", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject2 = objCreateFailure;
            }
        }
        Result.m1866constructorimpl(jSONObjectPut);
        jSONObject2 = jSONObjectPut;
        if (Result.m1869exceptionOrNullimpl(jSONObject2) == null) {
            jSONObject = jSONObject2;
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final JSONObject LIZJ(String key, Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            obj = "null";
        }
        try {
            JSONObject jSONObjectPut = jSONObject.put(key, obj);
            Result.m1866constructorimpl(jSONObjectPut);
            jSONObject2 = jSONObjectPut;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.uti.JSONUtilsKt", "safelyPutWithDefault", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            jSONObject2 = objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(jSONObject2) == null) {
            jSONObject = jSONObject2;
        }
        return jSONObject;
    }
}
