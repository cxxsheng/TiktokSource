package X;

import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0ipE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261570ipE {
    public static boolean LIZIZ() {
        return C1261340ior.LJIIJ.LIZLLL();
    }

    public static C1261580ipF LIZ(long j) {
        return C1261340ior.LJIIJ.LIZ(j, false);
    }

    public static void LIZJ(long j, long j2, String str) {
        if (C1261340ior.LJIIJ.LIZLLL()) {
            C1261340ior.LJFF(new C1261580ipF(j, j2, str, (Map<String, String>) null), true);
        }
    }

    public static void LIZLLL(long j, long j2, JSONObject jSONObject, Map<String, String> map) {
        if (C1261340ior.LJIIJ.LIZLLL()) {
            C1261340ior.LJFF(new C1261580ipF(j, j2, jSONObject, map), true);
        }
    }

    public static void LJ(long j, long j2, String str, Map<String, String> map) {
        if (C1261340ior.LJIIJ.LIZLLL()) {
            C1261340ior.LJFF(new C1261580ipF(j, j2, str, map), false);
        }
    }

    public static void LJFF(long j, long j2, JSONObject jSONObject, Map<String, String> map) {
        if (C1261340ior.LJIIJ.LIZLLL()) {
            C1261340ior.LJFF(new C1261580ipF(j, j2, jSONObject, map), false);
        }
    }
}
