package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02Fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599602Fj {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONArray LIZ(List list) {
        Object objPut;
        Intrinsics.checkNotNullParameter(list, "list");
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            try {
                if (obj instanceof Float) {
                    objPut = jSONArray.put(((Number) obj).floatValue());
                } else if (obj instanceof Long) {
                    objPut = jSONArray.put(((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    objPut = jSONArray.put(((Number) obj).intValue());
                } else if (obj instanceof Double) {
                    objPut = jSONArray.put(((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    objPut = jSONArray.put(obj);
                } else if (obj instanceof Boolean) {
                    objPut = jSONArray.put(((Boolean) obj).booleanValue());
                } else if (obj instanceof Map) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                    objPut = jSONArray.put(LIZIZ((Map) obj));
                } else if (obj instanceof List) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                    objPut = jSONArray.put(LIZ((List) obj));
                } else if (obj == null) {
                    objPut = jSONArray.put(JSONObject.NULL);
                } else {
                    objPut = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objPut);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.ut.con14", "litjson", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZIZ(Map map) {
        Object objPutOpt;
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Long) {
                    objPutOpt = jSONObject.putOpt(str, value);
                } else if (value instanceof Float) {
                    objPutOpt = jSONObject.putOpt(str, Double.valueOf(((Number) value).floatValue()));
                } else if ((value instanceof Integer) || (value instanceof Double) || (value instanceof String) || (value instanceof Boolean) || (value instanceof JSONObject) || (value instanceof JSONArray)) {
                    objPutOpt = jSONObject.putOpt(str, value);
                } else if (value instanceof Map) {
                    objPutOpt = jSONObject.putOpt(str, LIZIZ((Map) value));
                } else if (value instanceof List) {
                    objPutOpt = jSONObject.putOpt(str, LIZ((List) value));
                } else if (value == null) {
                    objPutOpt = jSONObject.putOpt(str, JSONObject.NULL);
                } else {
                    objPutOpt = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objPutOpt);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.ut.con14", "matjson", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return jSONObject;
    }
}
