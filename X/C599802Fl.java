package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C599802Fl {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZIZ(Map map) throws JSONException {
        if (map != null && !map.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                LIZJ(jSONObject, String.valueOf(key), entry.getValue());
            }
            return jSONObject;
        }
        return null;
    }

    public static JSONArray LIZ(List list) {
        if (list == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        try {
            for (Object obj : list) {
                if (obj instanceof Float) {
                    jSONArray.put(((Number) obj).floatValue());
                } else if (obj instanceof Long) {
                    jSONArray.put(((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    jSONArray.put(((Number) obj).intValue());
                } else if (obj instanceof Double) {
                    jSONArray.put(((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    jSONArray.put(obj);
                } else if (obj instanceof Boolean) {
                    jSONArray.put(((Boolean) obj).booleanValue());
                } else if (obj instanceof Map) {
                    try {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(LIZIZ((Map) obj));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ut.typ1", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                        boolean z = C911390ZiQ.LIZ;
                        C911390ZiQ.LIZIZ("LAI-TypeCastUtils", "list to json array failed");
                    }
                } else if (obj instanceof List) {
                    try {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                        jSONArray.put(LIZ((List) obj));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.ut.typ1", "litjson", "java/lang/Exception", ProfileManager.VERSION);
                        boolean z2 = C911390ZiQ.LIZ;
                        C911390ZiQ.LIZIZ("LAI-TypeCastUtils", "list to json array failed");
                    }
                } else {
                    jSONArray.put(obj);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return jSONArray;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ai.im.ut.typ1", "litjson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONArray;
        }
    }

    public static void LIZJ(JSONObject jSONObject, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Collection) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put(key, jSONArray);
                return;
            }
            if (obj instanceof Map) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key2 = entry.getKey();
                    LIZJ(jSONObject2, String.valueOf(key2), entry.getValue());
                }
                jSONObject.put(key, jSONObject2);
                return;
            }
            jSONObject.put(key, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ut.typ1", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZIZ("LAI-TypeCastUtils", "safePut: ");
        }
    }
}
