package X;

import Y.ACallableS413S0100000_26;
import bolts.Task;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS121S1000000_26;

/* renamed from: X.0gKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165900gKv {
    public static final Map<String, C1167100gMr> LIZ = new LinkedHashMap();
    public static long LIZIZ;

    public static C1167100gMr LIZ(String str) {
        if (str != null) {
            C1167100gMr c1167100gMr = (C1167100gMr) ((LinkedHashMap) LIZ).get(str);
            if (c1167100gMr == null) {
                return C1165890gKu.LIZ;
            }
            return c1167100gMr;
        }
        return C1165890gKu.LIZ;
    }

    public static void LIZIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - LIZIZ;
        LIZIZ = jCurrentTimeMillis;
        if (j < 500) {
            return;
        }
        if (str == null) {
            C1167100gMr c1167100gMr = C1165890gKu.LIZ;
            return;
        }
        Task.callInBackground(new ACallableS413S0100000_26(new ALambdaS121S1000000_26(str, 5), (Function0<Unit>) 16));
        C1167100gMr c1167100gMr2 = new C1167100gMr(str);
        c1167100gMr2.LIZIZ = jCurrentTimeMillis;
        c1167100gMr2.LIZJ = 0L;
        LIZ.put(str, c1167100gMr2);
    }
}
