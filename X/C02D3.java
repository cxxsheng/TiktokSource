package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@ABKey("user_api_parse_response_opt_ab")
/* renamed from: X.02D3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02D3 {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "user_api_parse_response_opt_ab", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.use26", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }

    @JvmStatic
    public static final boolean LIZLLL(Number number) {
        if ((number instanceof Double) && (Double.isInfinite(number.doubleValue()) || Double.isNaN(number.doubleValue()))) {
            return false;
        }
        if (number instanceof Float) {
            if (Float.isInfinite(number.floatValue()) || Float.isNaN(number.floatValue())) {
                return false;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final BigDecimal LJ(Object obj) {
        if (Intrinsics.areEqual(JSONObject.NULL, obj)) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        if (!(obj instanceof Double) && !(obj instanceof Float)) {
            if (!(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                try {
                    return new BigDecimal(obj.toString());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.use26", "obtbigdec6", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            return new BigDecimal(((Number) obj).longValue());
        }
        if (!LIZLLL((Number) obj)) {
            return null;
        }
        return new BigDecimal(obj.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LIZJ(Number number, Number number2) {
        if (!LIZLLL(number) || !LIZLLL(number2)) {
            return false;
        }
        if (Intrinsics.areEqual(number.getClass(), number2.getClass()) && (number instanceof Comparable)) {
            if (((Comparable) number).compareTo(number2) != 0) {
                return false;
            }
            return true;
        }
        BigDecimal bigDecimalLJ = LJ(number);
        BigDecimal bigDecimalLJ2 = LJ(number2);
        if (bigDecimalLJ == null || bigDecimalLJ2 == null || bigDecimalLJ.compareTo(bigDecimalLJ2) != 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(JSONArray jSONArray, Object obj) {
        if (!(obj instanceof JSONArray) || jSONArray.length() != ((JSONArray) obj).length()) {
            return false;
        }
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj2 = jSONArray.get(i);
                Object obj3 = ((JSONArray) obj).get(i);
                if (obj2 instanceof JSONObject) {
                    Intrinsics.checkNotNull(obj3);
                    if (!LIZIZ(obj3, (JSONObject) obj2)) {
                        return false;
                    }
                } else if (obj2 instanceof JSONArray) {
                    Intrinsics.checkNotNull(obj3);
                    if (!LIZ((JSONArray) obj2, obj3)) {
                        return false;
                    }
                } else {
                    if (obj2 instanceof Number) {
                        if ((obj3 instanceof Number) && LIZJ((Number) obj2, (Number) obj3)) {
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(obj2, obj3)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.use26", "isjsonarsim2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(Object obj, JSONObject jSONObject) {
        if (!(obj instanceof JSONObject) || jSONObject.length() != ((JSONObject) obj).length()) {
            return false;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj2 = jSONObject.get(next);
                Object obj3 = ((JSONObject) obj).get(next);
                if (obj2 instanceof JSONObject) {
                    Intrinsics.checkNotNull(obj3);
                    if (!LIZIZ(obj3, (JSONObject) obj2)) {
                        return false;
                    }
                } else if (obj2 instanceof JSONArray) {
                    Intrinsics.checkNotNull(obj3);
                    if (!LIZ((JSONArray) obj2, obj3)) {
                        return false;
                    }
                } else {
                    if (obj2 instanceof Number) {
                        if ((obj3 instanceof Number) && LIZJ((Number) obj2, (Number) obj3)) {
                        }
                        return false;
                    }
                    if (!Intrinsics.areEqual(obj2, obj3)) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.use26", "isjsonobsim2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
