package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.02GR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GR {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> LJFF(Map<K, ? extends V> map) {
        if (!TypeIntrinsics.isMutableMap(map)) {
            return MapsKt__MapsKt.toMutableMap(map);
        }
        return map;
    }

    public static final Boolean LIZIZ(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        Long lLJ = LJ(obj);
        if (lLJ != null && lLJ.longValue() == 1) {
            return Boolean.TRUE;
        }
        Long lLJ2 = LJ(obj);
        if (lLJ2 != null && lLJ2.longValue() == 0) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final Float LIZJ(Object obj) {
        Float floatOrNull;
        if (obj instanceof Float) {
            floatOrNull = (Float) obj;
        } else if (obj instanceof Number) {
            floatOrNull = Float.valueOf((float) ((Number) obj).doubleValue());
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) obj);
        }
        if (floatOrNull != null && Float.isNaN(floatOrNull.floatValue())) {
            return null;
        }
        return floatOrNull;
    }

    public static final Integer LJII(double d) {
        Object objCreateFailure;
        try {
            objCreateFailure = Integer.valueOf(MathKt__MathJVMKt.roundToInt(d));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataConvertExtKt", "yataRoundToIntOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Integer) objCreateFailure;
    }

    public static final Long LJIIIIZZ(double d) {
        Object objCreateFailure;
        try {
            objCreateFailure = Long.valueOf(MathKt__MathJVMKt.roundToLong(d));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataConvertExtKt", "yataRoundToLongOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Long) objCreateFailure;
    }

    public static final Double LIZ(Object obj) {
        Object objCreateFailure;
        try {
            if (obj instanceof Double) {
                objCreateFailure = (Double) obj;
            } else if (obj instanceof Float) {
                objCreateFailure = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(obj.toString());
            } else if (obj instanceof Number) {
                objCreateFailure = Double.valueOf(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                objCreateFailure = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataConvertExtKt", "yataAsDoubleOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Double d = (Double) objCreateFailure;
        if (d != null && Double.isNaN(d.doubleValue())) {
            return null;
        }
        return d;
    }

    public static final Integer LIZLLL(Object obj) {
        Object objCreateFailure;
        Double doubleOrNull;
        Object obj2 = null;
        try {
            if (obj instanceof Integer) {
                objCreateFailure = (Integer) obj;
            } else if (obj instanceof Number) {
                objCreateFailure = LJII(((Number) obj).doubleValue());
            } else if ((obj instanceof String) && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj)) != null) {
                objCreateFailure = LJII(doubleOrNull.doubleValue());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataConvertExtKt", "yataAsIntOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (Integer) obj2;
    }

    public static final Long LJ(Object obj) {
        Object objCreateFailure;
        Double doubleOrNull;
        Object obj2 = null;
        try {
            if (obj instanceof Long) {
                objCreateFailure = (Long) obj;
            } else if (obj instanceof Number) {
                objCreateFailure = LJIIIIZZ(((Number) obj).doubleValue());
            } else if ((obj instanceof String) && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull((String) obj)) != null) {
                objCreateFailure = LJIIIIZZ(doubleOrNull.doubleValue());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.ut.YataConvertExtKt", "yataAsLongOrNull", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (Long) obj2;
    }

    public static final Map LJI(String str, Map map) {
        Object obj;
        Object obj2 = null;
        if (map != null) {
            obj = map.get(str);
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            obj2 = obj;
        }
        return (Map) obj2;
    }
}
