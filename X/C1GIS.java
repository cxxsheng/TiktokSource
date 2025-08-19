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

/* renamed from: X.1GIS, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIS {
    @JvmStatic
    public static final String LJIJI(Object obj) {
        if (obj == null) {
            return "null";
        }
        String strLIZLLL = C02HQ.LIZLLL(obj);
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    @JvmStatic
    public static final boolean LJIIIZ(Object obj) {
        if (obj == null || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final long LJIIZILJ(Object obj) {
        try {
            return (long) LJIJ(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "tlon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    @JvmStatic
    public static final int LJIILLIIL(Object obj) {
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
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "toIndexInt", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    @JvmStatic
    public static final double LJIJ(Object obj) {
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
    public static final Number LJIILJJIL(Object obj) {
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
            d = -LJIJ(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "negate", "java/lang/Throwable", ProfileManager.VERSION);
            d = Double.NaN;
        }
        return Double.valueOf(d);
    }

    @JvmStatic
    public static final long LIZIZ(Object obj, Object obj2) {
        return LJIIZILJ(obj2) ^ LJIIZILJ(obj);
    }

    @JvmStatic
    public static final boolean LJI(Object obj, Object obj2) {
        try {
            boolean zLJIIIZ = LJIIIZ(obj);
            boolean zLJIIIZ2 = LJIIIZ(obj2);
            if (!zLJIIIZ || !zLJIIIZ2) {
                return false;
            }
            return LIZLLL(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "greater", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LJIIJ(Object obj, Object obj2) {
        try {
            boolean zLJIIIZ = LJIIIZ(obj);
            boolean zLJIIIZ2 = LJIIIZ(obj2);
            if (!zLJIIIZ || !zLJIIIZ2) {
                return false;
            }
            return LJ(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "less", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJIILIIL(Object obj, Object obj2) {
        double dLJIJ;
        try {
            dLJIJ = LJIJ(obj) * LJIJ(obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "multiply", "java/lang/Throwable", ProfileManager.VERSION);
            dLJIJ = Double.NaN;
        }
        return Double.valueOf(dLJIJ);
    }

    @JvmStatic
    public static final Object LJIILL(Object obj, Object obj2) {
        double dPow;
        try {
            dPow = Math.pow(LJIJ(obj), LJIJ(obj2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "power", "java/lang/Throwable", ProfileManager.VERSION);
            dPow = Double.NaN;
        }
        return Double.valueOf(dPow);
    }

    @JvmStatic
    public static final boolean LIZLLL(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            if (((String) obj).compareTo((String) obj2) > 0) {
                return true;
            }
            return false;
        }
        if (LJIJ(obj) > LJIJ(obj2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            if (((String) obj).compareTo((String) obj2) < 0) {
                return true;
            }
            return false;
        }
        if (LJIJ(obj) < LJIJ(obj2)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJII(Object obj, Object obj2) {
        try {
            boolean zLJIIIZ = LJIIIZ(obj);
            boolean zLJIIIZ2 = LJIIIZ(obj2);
            if (!zLJIIIZ || !zLJIIIZ2) {
                return false;
            }
            return !LJ(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "greaterEqual", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final boolean LJIIJJI(Object obj, Object obj2) {
        try {
            boolean zLJIIIZ = LJIIIZ(obj);
            boolean zLJIIIZ2 = LJIIIZ(obj2);
            if (!zLJIIIZ || !zLJIIIZ2) {
                return false;
            }
            return !LIZLLL(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "lessEqual", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJIIL(Object obj, Object obj2) {
        boolean z;
        try {
            double dLJIJ = LJIJ(obj);
            double dLJIJ2 = LJIJ(obj2);
            if (dLJIJ2 == 0.0d) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return Double.valueOf(Double.NaN);
            }
            return Double.valueOf(dLJIJ % dLJIJ2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "mod", "java/lang/Throwable", ProfileManager.VERSION);
            return Double.valueOf(Double.NaN);
        }
    }

    @JvmStatic
    public static final Object LIZJ(Object obj, Object obj2) {
        boolean z;
        double d;
        try {
            double dLJIJ = LJIJ(obj);
            double dLJIJ2 = LJIJ(obj2);
            boolean z2 = true;
            if (dLJIJ2 == 0.0d) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                d = dLJIJ / dLJIJ2;
            } else {
                if (dLJIJ != 0.0d) {
                    z2 = false;
                }
                if (z2) {
                    d = Double.NaN;
                } else if (dLJIJ > 0.0d) {
                    d = Double.POSITIVE_INFINITY;
                } else {
                    d = Double.NEGATIVE_INFINITY;
                }
            }
            return Double.valueOf(d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "divide", "java/lang/Throwable", ProfileManager.VERSION);
            return Double.valueOf(Double.NaN);
        }
    }

    @JvmStatic
    public static final boolean LJFF(Object obj, Object obj2) {
        try {
            boolean zLJIIIZ = LJIIIZ(obj);
            boolean zLJIIIZ2 = LJIIIZ(obj2);
            if (zLJIIIZ && zLJIIIZ2) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof String) && (obj2 instanceof String)) {
                        return obj.equals(obj2);
                    }
                    if (LJIJ(obj) != LJIJ(obj2)) {
                        return false;
                    }
                    return true;
                }
                return Intrinsics.areEqual(obj, obj2);
            }
            return Intrinsics.areEqual(obj, obj2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.api.bui5.TempoBuiltinOperators", "equ", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final Object LJIIIIZZ(Object obj, Object obj2) {
        int iIntValue;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Collection) {
            return CollectionsKt___CollectionsKt.elementAtOrNull((Iterable) obj, LJIILLIIL(obj2));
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
            return orNull.toString();
        }
        if (!(obj instanceof Object[])) {
            return null;
        }
        return ArraysKt___ArraysKt.getOrNull((Object[]) obj, LJIILLIIL(obj2));
    }

    @JvmStatic
    public static final Object LIZ(Object obj, Object obj2) {
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue() + ((Number) obj2).doubleValue());
            }
            if (obj2 instanceof String) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C02HQ.LIZLLL(obj));
                sb.append(obj2);
                return StringBuilderCache.release(sb);
            }
            if (obj2 == null) {
                return obj;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C02HQ.LIZLLL(obj));
            sb2.append(LJIJI(obj2));
            return StringBuilderCache.release(sb2);
        }
        if (obj instanceof String) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((String) obj);
            sb3.append(LJIJI(obj2));
            return StringBuilderCache.release(sb3);
        }
        if (obj == null) {
            if (obj2 instanceof String) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append((String) null);
                sb4.append(obj2);
                return StringBuilderCache.release(sb4);
            }
            if (obj2 == null) {
                return 0;
            }
            if (obj2 instanceof Number) {
                return obj2;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("null");
            sb5.append(LJIJI(obj2));
            return StringBuilderCache.release(sb5);
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(LJIJI(obj));
        sb6.append(LJIJI(obj2));
        return StringBuilderCache.release(sb6);
    }
}
