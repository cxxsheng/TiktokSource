package X;

import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* renamed from: X.0aST, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939940aST {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(Object cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (!(cur instanceof Integer) && !Intrinsics.areEqual(cur, DoubleCompanionObject.INSTANCE) && !Intrinsics.areEqual(cur, LongCompanionObject.INSTANCE) && !Intrinsics.areEqual(cur, FloatCompanionObject.INSTANCE)) {
            if (cur instanceof String) {
                return (String) cur;
            }
            return (String) cur;
        }
        return cur.toString();
    }

    public static double LIZIZ(Object cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (cur instanceof Integer) {
            return ((Number) cur).intValue();
        }
        if (cur instanceof Double) {
            return ((Number) cur).doubleValue();
        }
        if (cur instanceof Float) {
            return ((Number) cur).floatValue();
        }
        if (cur instanceof Long) {
            return ((Number) cur).longValue();
        }
        if (cur instanceof String) {
            return Double.parseDouble((String) cur);
        }
        return ((Double) cur).doubleValue();
    }

    public static float LIZJ(Object cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (cur instanceof Integer) {
            return ((Number) cur).intValue();
        }
        if (cur instanceof Double) {
            return (float) ((Number) cur).doubleValue();
        }
        if (cur instanceof Long) {
            return ((Number) cur).longValue();
        }
        if (cur instanceof String) {
            return Float.parseFloat((String) cur);
        }
        if (cur instanceof Float) {
            return ((Number) cur).floatValue();
        }
        return ((Float) cur).floatValue();
    }

    public static int LIZLLL(Object cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (cur instanceof Integer) {
            return ((Number) cur).intValue();
        }
        if (cur instanceof Double) {
            return (int) ((Number) cur).doubleValue();
        }
        if (cur instanceof Float) {
            return (int) ((Number) cur).floatValue();
        }
        if (cur instanceof Long) {
            return (int) ((Number) cur).longValue();
        }
        if (cur instanceof String) {
            return Integer.parseInt((String) cur);
        }
        return ((Integer) cur).intValue();
    }

    public static long LJ(Object cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        if (cur instanceof Integer) {
            return ((Number) cur).intValue();
        }
        if (cur instanceof Double) {
            return (long) ((Number) cur).doubleValue();
        }
        if (cur instanceof Long) {
            return ((Number) cur).longValue();
        }
        if (cur instanceof String) {
            return Long.parseLong((String) cur);
        }
        if (cur instanceof Float) {
            return (long) ((Number) cur).floatValue();
        }
        return ((Long) cur).longValue();
    }

    public static Object LIZ(Object obj, Object obj2) {
        if (obj2 instanceof Integer) {
            if (obj != null) {
                return Integer.valueOf(LIZLLL(obj));
            }
            return null;
        }
        if (obj2 instanceof Double) {
            if (obj != null) {
                return Double.valueOf(LIZIZ(obj));
            }
            return null;
        }
        if (obj2 instanceof Long) {
            if (obj != null) {
                return Long.valueOf(LJ(obj));
            }
            return null;
        }
        if (obj2 instanceof String) {
            return String.valueOf(obj);
        }
        if (!(obj2 instanceof Float)) {
            return obj;
        }
        if (obj != null) {
            return Float.valueOf(LIZJ(obj));
        }
        return null;
    }
}
