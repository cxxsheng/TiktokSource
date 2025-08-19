package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.02B2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02B2 {
    @JvmStatic
    public static final boolean LIZIZ(Object obj) {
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

    @JvmStatic
    public static final String LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Double) {
            Number number = (Number) obj;
            long jDoubleValue = (long) number.doubleValue();
            if (number.doubleValue() == jDoubleValue) {
                return String.valueOf(jDoubleValue);
            }
            return obj.toString();
        }
        if (obj instanceof Float) {
            Number number2 = (Number) obj;
            long jFloatValue = (long) number2.floatValue();
            if (number2.floatValue() == jFloatValue) {
                return String.valueOf(jFloatValue);
            }
            return obj.toString();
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
}
