package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1GIP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIP {
    @JvmStatic
    public static final String LJIJ(Object obj) {
        if (obj == null) {
            return "null";
        }
        String strLIZ = C02B2.LIZ(obj);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Object obj) {
        if (obj == null || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final long LJIILLIIL(Object obj) {
        try {
            return (long) LJIIZILJ(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "tlon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    @JvmStatic
    public static final int LJIILL(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Number) {
                    return ((Number) obj).intValue();
                }
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
                return -1;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "toIndexInt", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    @JvmStatic
    public static final double LJIIZILJ(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        if (obj instanceof String) {
            if (StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                return 0.0d;
            }
            return Double.parseDouble((String) obj);
        }
        if (obj instanceof Boolean) {
            if (!((Boolean) obj).booleanValue()) {
                return 0.0d;
            }
            return 1.0d;
        }
        throw new IllegalArgumentException();
    }

    @JvmStatic
    public static final Number LJIILIIL(Object obj) {
        double d;
        if (obj instanceof Long) {
            return Long.valueOf(-((Number) obj).longValue());
        }
        if (obj instanceof Double) {
            return Double.valueOf(-((Number) obj).doubleValue());
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(-((Number) obj).intValue());
        }
        if (obj instanceof Float) {
            return Float.valueOf(-((Number) obj).floatValue());
        }
        try {
            d = -LJIIZILJ(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "negate", "java/lang/Throwable", ProfileManager.VERSION);
            d = Double.NaN;
        }
        return Double.valueOf(d);
    }

    @JvmStatic
    public static final boolean LJFF(Object obj, Object obj2) {
        try {
            boolean zLJIIIIZZ = LJIIIIZZ(obj);
            boolean zLJIIIIZZ2 = LJIIIIZZ(obj2);
            if (!zLJIIIIZZ || !zLJIIIIZZ2) {
                return false;
            }
            return LIZJ(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "greater", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LJIIIZ(Object obj, Object obj2) {
        try {
            boolean zLJIIIIZZ = LJIIIIZZ(obj);
            boolean zLJIIIIZZ2 = LJIIIIZZ(obj2);
            if (!zLJIIIIZZ || !zLJIIIIZZ2) {
                return false;
            }
            return LIZLLL(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "less", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJIIL(Object obj, Object obj2) {
        double dLJIIZILJ;
        try {
            dLJIIZILJ = LJIIZILJ(obj) * LJIIZILJ(obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "multiply", "java/lang/Throwable", ProfileManager.VERSION);
            dLJIIZILJ = Double.NaN;
        }
        return Double.valueOf(dLJIIZILJ);
    }

    @JvmStatic
    public static final Object LJIILJJIL(Object obj, Object obj2) {
        double dPow;
        try {
            dPow = Math.pow(LJIIZILJ(obj), LJIIZILJ(obj2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "power", "java/lang/Throwable", ProfileManager.VERSION);
            dPow = Double.NaN;
        }
        return Double.valueOf(dPow);
    }

    @JvmStatic
    public static final Object LIZIZ(Object obj, Object obj2) {
        double d;
        try {
            double dLJIIZILJ = LJIIZILJ(obj);
            double dLJIIZILJ2 = LJIIZILJ(obj2);
            if (dLJIIZILJ2 != 0.0d) {
                d = dLJIIZILJ / dLJIIZILJ2;
            } else if (dLJIIZILJ == 0.0d) {
                d = Double.NaN;
            } else if (dLJIIZILJ > 0.0d) {
                d = Double.POSITIVE_INFINITY;
            } else {
                d = Double.NEGATIVE_INFINITY;
            }
            return Double.valueOf(d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "divide", "java/lang/Throwable", ProfileManager.VERSION);
            return Double.valueOf(Double.NaN);
        }
    }

    @JvmStatic
    public static final boolean LIZJ(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            if (((String) obj).compareTo((String) obj2) > 0) {
                return true;
            }
            return false;
        }
        if (LJIIZILJ(obj) > LJIIZILJ(obj2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            if (((String) obj).compareTo((String) obj2) < 0) {
                return true;
            }
            return false;
        }
        if (LJIIZILJ(obj) < LJIIZILJ(obj2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(Object obj, Object obj2) {
        try {
            boolean zLJIIIIZZ = LJIIIIZZ(obj);
            boolean zLJIIIIZZ2 = LJIIIIZZ(obj2);
            if (!zLJIIIIZZ || !zLJIIIIZZ2) {
                return false;
            }
            return !LIZLLL(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "greaterEqual", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LJIIJ(Object obj, Object obj2) {
        try {
            boolean zLJIIIIZZ = LJIIIIZZ(obj);
            boolean zLJIIIIZZ2 = LJIIIIZZ(obj2);
            if (!zLJIIIIZZ || !zLJIIIIZZ2) {
                return false;
            }
            return !LIZJ(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "lessEqual", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJIIJJI(Object obj, Object obj2) {
        try {
            double dLJIIZILJ = LJIIZILJ(obj);
            double dLJIIZILJ2 = LJIIZILJ(obj2);
            if (dLJIIZILJ2 == 0.0d) {
                return Double.valueOf(Double.NaN);
            }
            return Double.valueOf(dLJIIZILJ % dLJIIZILJ2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "mod", "java/lang/Throwable", ProfileManager.VERSION);
            return Double.valueOf(Double.NaN);
        }
    }

    @JvmStatic
    public static final boolean LJ(Object obj, Object obj2) {
        try {
            boolean zLJIIIIZZ = LJIIIIZZ(obj);
            boolean zLJIIIIZZ2 = LJIIIIZZ(obj2);
            if (zLJIIIIZZ && zLJIIIIZZ2) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof String) && (obj2 instanceof String)) {
                        return obj.equals(obj2);
                    }
                    if (LJIIZILJ(obj) != LJIIZILJ(obj2)) {
                        return false;
                    }
                    return true;
                }
                return Intrinsics.areEqual(obj, obj2);
            }
            return Intrinsics.areEqual(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.expr.bui5.SlcBuiltinOperators", "equ", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJII(Object obj, Object obj2) {
        int iIntValue;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Collection) {
            return CollectionsKt___CollectionsKt.elementAtOrNull((Iterable) obj, LJIILL(obj2));
        }
        if (obj instanceof Map) {
            return ((Map) obj).get(obj2);
        }
        if (obj instanceof String) {
            if (obj2 instanceof Number) {
                iIntValue = ((Number) obj2).intValue();
            } else {
                iIntValue = -1;
            }
            Character orNull = StringsKt___StringsKt.getOrNull((CharSequence) obj, iIntValue);
            if (orNull == null) {
                return null;
            }
            return String.valueOf(orNull.charValue());
        }
        if (!(obj instanceof Object[])) {
            return null;
        }
        return ArraysKt___ArraysKt.getOrNull((Object[]) obj, LJIILL(obj2));
    }

    @JvmStatic
    public static final Object LIZ(Object obj, Object obj2) {
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue() + ((Number) obj2).doubleValue());
            }
            if (obj2 instanceof String) {
                return Intrinsics.stringPlus(C02B2.LIZ(obj), obj2);
            }
            if (obj2 == null) {
                return obj;
            }
            return Intrinsics.stringPlus(C02B2.LIZ(obj), LJIJ(obj2));
        }
        if (obj instanceof String) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) obj);
            sb.append(LJIJ(obj2));
            return StringBuilderCache.release(sb);
        }
        if (obj == null) {
            if (obj2 instanceof String) {
                return Intrinsics.stringPlus(null, obj2);
            }
            if (obj2 == null) {
                return 0;
            }
            if (obj2 instanceof Number) {
                return obj2;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("null");
            sb2.append(LJIJ(obj2));
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LJIJ(obj));
        sb3.append(LJIJ(obj2));
        return StringBuilderCache.release(sb3);
    }
}
