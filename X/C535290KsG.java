package X;

import java.text.SimpleDateFormat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535290KsG {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");

    public static String LIZ(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            sb.append(str3);
                        }
                    } else {
                        sb.append(str4);
                    }
                } else {
                    sb.append(str3);
                    sb.append(str4);
                }
            } else {
                sb.append(str2);
            }
        } else {
            sb.append(str3);
            sb.append(str2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZIZ(String str, String str2, String str3, String str4, Map map) {
        String strLIZ = LIZ(1, str, str2, str3, str4);
        Object obj = map.get(strLIZ);
        Object objValueOf = Double.valueOf(0.0d);
        if (obj == null) {
            obj = objValueOf;
        }
        double d = 1;
        map.put(strLIZ, Double.valueOf(((Number) obj).doubleValue() + d));
        String strLIZ2 = LIZ(2, str, str2, str3, str4);
        Object obj2 = map.get(strLIZ2);
        if (obj2 == null) {
            obj2 = objValueOf;
        }
        map.put(strLIZ2, Double.valueOf(((Number) obj2).doubleValue() + d));
        String strLIZ3 = LIZ(3, str, str2, str3, str4);
        Object obj3 = map.get(strLIZ3);
        if (obj3 == null) {
            obj3 = objValueOf;
        }
        map.put(strLIZ3, Double.valueOf(((Number) obj3).doubleValue() + d));
        String strLIZ4 = LIZ(4, str, str2, str3, str4);
        Object obj4 = map.get(strLIZ4);
        if (obj4 == null) {
            obj4 = objValueOf;
        }
        map.put(strLIZ4, Double.valueOf(((Number) obj4).doubleValue() + d));
        String strLIZ5 = LIZ(5, str, str2, str3, str4);
        Object obj5 = map.get(strLIZ5);
        if (obj5 == null) {
            obj5 = objValueOf;
        }
        map.put(strLIZ5, Double.valueOf(((Number) obj5).doubleValue() + d));
        String strLIZ6 = LIZ(6, str, str2, str3, str4);
        Object obj6 = map.get(strLIZ6);
        if (obj6 != null) {
            objValueOf = obj6;
        }
        map.put(strLIZ6, Double.valueOf(((Number) objValueOf).doubleValue() + d));
    }
}
