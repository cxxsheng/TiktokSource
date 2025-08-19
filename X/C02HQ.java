package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02HQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HQ {
    public static final C02HQ LIZ = new C02HQ();

    public static long LJFF() {
        return System.currentTimeMillis() / 1000;
    }

    public static boolean LIZ(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE) || Intrinsics.areEqual(obj, "true") || Intrinsics.areEqual(obj, (Object) 1)) {
            return true;
        }
        return false;
    }

    public final Object LJ(Object obj) {
        if (obj instanceof JSONObject) {
            return LJII((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        return LJI((JSONArray) obj);
    }

    public final ArrayList<Object> LJI(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList<Object> arrayList = new ArrayList<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(LJ(jSONArray.opt(i)));
        }
        return arrayList;
    }

    public static long LIZJ(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    return ((Number) obj).longValue();
                }
                if (obj instanceof String) {
                    return Long.parseLong((String) obj);
                }
                throw new IllegalArgumentException("无法转换为Long：非法的参数类型");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.uti.TempoExprUtil", "asLong", "java/lang/Throwable", ProfileManager.VERSION);
                return 0L;
            }
        }
        return 0L;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof String) {
            if (((CharSequence) obj).length() <= 0) {
                return false;
            }
        } else {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            if (obj instanceof Number) {
                double dDoubleValue = ((Number) obj).doubleValue();
                if (dDoubleValue == 0.0d || Double.isNaN(dDoubleValue)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final Map<Object, Object> LJII(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            linkedHashMap.put(next, LJ(jSONObject.opt(next)));
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final String LIZLLL(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            long jDoubleValue = (long) number.doubleValue();
            double dDoubleValue = number.doubleValue();
            double d = jDoubleValue;
            Intrinsics.checkNotNull(Double.valueOf(dDoubleValue), "null cannot be cast to non-null type java.lang.Double");
            if (dDoubleValue == d) {
                return String.valueOf(jDoubleValue);
            }
            return String.valueOf(number.doubleValue());
        }
        if (obj instanceof Float) {
            Number number2 = (Number) obj;
            long jFloatValue = (long) number2.floatValue();
            float fFloatValue = number2.floatValue();
            float f = jFloatValue;
            Intrinsics.checkNotNull(Float.valueOf(fFloatValue), "null cannot be cast to non-null type java.lang.Float");
            if (fFloatValue == f) {
                return String.valueOf(jFloatValue);
            }
            return String.valueOf(number2.floatValue());
        }
        if (obj instanceof Long) {
            return obj.toString();
        }
        if (obj instanceof Integer) {
            return obj.toString();
        }
        if (obj instanceof Short) {
            return obj.toString();
        }
        if (obj instanceof Byte) {
            return obj.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Character)) {
            return null;
        }
        return obj.toString();
    }

    public static int LIZIZ(Object obj, int i) {
        if (obj == null) {
            return i;
        }
        try {
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            throw new IllegalArgumentException("无法转换为Int：非法的参数类型");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.uti.TempoExprUtil", "asint3", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }
}
