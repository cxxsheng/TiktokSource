package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948712ug {
    public static final JSONObject LJII(C0ISC c0isc) {
        Object objLIZLLL;
        if (c0isc != null) {
            objLIZLLL = c0isc.LIZLLL("real_track");
        } else {
            objLIZLLL = null;
        }
        if (!(objLIZLLL instanceof JSONObject)) {
            return null;
        }
        return (JSONObject) objLIZLLL;
    }

    public static double LIZIZ(AbstractC19939512tC abstractC19939512tC, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJIIJ(abstractC19939512tC, key, Double.valueOf(0.0d)).doubleValue();
    }

    public static final JSONArray LJI(C0ISC c0isc, String key) {
        Object objLIZLLL;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c0isc != null) {
            objLIZLLL = c0isc.LIZLLL(key);
        } else {
            objLIZLLL = null;
        }
        if (!(objLIZLLL instanceof JSONArray)) {
            return null;
        }
        return (JSONArray) objLIZLLL;
    }

    public static final String LJIIJJI(C0ISC c0isc, String key) {
        Object objLIZLLL;
        Intrinsics.checkNotNullParameter(key, "key");
        if (c0isc != null && (objLIZLLL = c0isc.LIZLLL(key)) != null) {
            return objLIZLLL.toString();
        }
        return null;
    }

    public static void LIZ(AbstractC19939512tC abstractC19939512tC, String key, Number number) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (abstractC19939512tC != null) {
            abstractC19939512tC.LIZ(key, number, false);
        }
    }

    public static final void LJIIL(C0ISC c0isc, String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (c0isc != null) {
            c0isc.LJFF(obj, key);
        }
    }

    public static void LJIILIIL(AbstractC19939512tC abstractC19939512tC, String key, Number number) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (abstractC19939512tC != null) {
            abstractC19939512tC.LJI(key, number, false);
        }
    }

    public static final float LIZJ(C0ISC c0isc, String key, float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJIIJ(c0isc, key, Float.valueOf(f)).floatValue();
    }

    public static final int LJ(C0ISC c0isc, String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJIIJ(c0isc, key, Integer.valueOf(i)).intValue();
    }

    public static final long LJIIIIZZ(C0ISC c0isc, String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJIIJ(c0isc, key, Long.valueOf(j)).longValue();
    }

    public static final Number LJIIJ(C0ISC c0isc, String key, Number defValue) {
        Object objLIZLLL;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (c0isc != null) {
            objLIZLLL = c0isc.LIZLLL(key);
        } else {
            objLIZLLL = null;
        }
        Number numberLIZJ = C620002Nf.LIZJ(objLIZLLL);
        if (numberLIZJ != null) {
            return numberLIZJ;
        }
        return defValue;
    }
}
