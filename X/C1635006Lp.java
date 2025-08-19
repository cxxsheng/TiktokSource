package X;

import java.util.HashMap;

/* renamed from: X.06Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1635006Lp {
    public static final HashMap<String, String> LIZ = new HashMap<>();

    public static String LIZ(double d) {
        return (d >= 1.0d || d < 0.0d) ? d < 2.0d ? "P1" : d < 3.0d ? "P2" : "OTHER" : "P0";
    }
}
