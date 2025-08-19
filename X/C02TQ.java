package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.JSONNullException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.02TQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TQ {
    public static String LJI(Object obj) {
        if (obj == JSONObject.NULL) {
            return null;
        }
        return (String) obj;
    }

    public static boolean LIZ(Object obj) {
        Boolean boolLIZIZ = LIZIZ(obj);
        if (boolLIZIZ != null) {
            return boolLIZIZ.booleanValue();
        }
        throw new JSONNullException();
    }

    public static int LIZLLL(Object obj) {
        Integer numLJ = LJ(obj);
        if (numLJ != null) {
            return numLJ.intValue();
        }
        throw new JSONNullException();
    }

    public static Boolean LIZIZ(Object obj) {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        if ("true".equalsIgnoreCase(str)) {
            return Boolean.TRUE;
        }
        if (!"false".equalsIgnoreCase(str)) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static Integer LJ(Object obj) {
        Integer numValueOf = null;
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (!(obj instanceof String)) {
            return null;
        }
        try {
            numValueOf = Integer.valueOf((int) Double.parseDouble((String) obj));
            return numValueOf;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.mem32.jso6", "tint20", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return numValueOf;
        }
    }

    public static float LIZJ(Object obj) throws NumberFormatException {
        Float fValueOf;
        Double dValueOf = null;
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Float) {
                fValueOf = (Float) obj;
                if (fValueOf.floatValue() == -0.0f) {
                    fValueOf = Float.valueOf(0.0f);
                }
            } else {
                if (obj instanceof Double) {
                    dValueOf = (Double) obj;
                } else if (obj instanceof Number) {
                    dValueOf = Double.valueOf(((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    try {
                        dValueOf = Double.valueOf((String) obj);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.mem32.jso6", "toDouble", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                }
                fValueOf = Float.valueOf(dValueOf.floatValue());
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
        }
        throw new JSONNullException();
    }

    public static long LJFF(Object obj) {
        Long lValueOf;
        if (obj != null && obj != JSONObject.NULL) {
            if (obj instanceof Long) {
                lValueOf = (Long) obj;
            } else if (obj instanceof Number) {
                lValueOf = Long.valueOf(((Number) obj).longValue());
            } else if (obj instanceof String) {
                try {
                    lValueOf = Long.valueOf((long) Double.parseDouble((String) obj));
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mem32.jso6", "tlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
                }
            }
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
        }
        throw new JSONNullException();
    }
}
