package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HP1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HP1 {
    public static final <K, V> JSONObject LIZ(Map<K, ? extends V> map) throws JSONException {
        String name;
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            if (!(key instanceof String)) {
                key = (K) null;
            }
            String str = key;
            if (str == null) {
                str = "null";
            }
            Object value = entry.getValue();
            if (value != null && !Intrinsics.areEqual(value, JSONObject.NULL)) {
                if (!(value instanceof JSONArray) && !(value instanceof JSONObject)) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.MonitorLifecycleServiceImplKt", "wra", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (value instanceof Collection) {
                        jSONArray = new JSONArray((Collection) value);
                    } else if (value.getClass().isArray()) {
                        jSONArray = new JSONArray(value);
                    } else if (value instanceof Map) {
                        value = LIZ((Map) value);
                    } else if (!(value instanceof Boolean) && !(value instanceof Byte) && !(value instanceof Character) && !(value instanceof Double) && !(value instanceof Float) && !(value instanceof Integer) && !(value instanceof Long) && !(value instanceof Short) && !(value instanceof String)) {
                        Package r0 = value.getClass().getPackage();
                        if (r0 != null && (name = r0.getName()) != null && StringsKt__StringsJVMKt.startsWith$default(name, "java.", false, 2, null)) {
                            value = value.toString();
                        } else {
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            value = JSONObject.NULL;
                        }
                    }
                    value = jSONArray;
                }
            } else {
                value = JSONObject.NULL;
            }
            jSONObject.put(str, value);
        }
        return jSONObject;
    }
}
