package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NG4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG4 {
    public static final Map<String, C0NG5> LIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static Long LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Long) ((LinkedHashMap) LIZIZ).get(key);
    }

    public static C0NG5 LIZJ(String str) {
        Map<String, C0NG5> map = LIZ;
        C0NG5 c0ng5 = (C0NG5) ((LinkedHashMap) map).get(str);
        if (c0ng5 == null) {
            C0NG5 c0ng52 = new C0NG5(0);
            map.put(str, c0ng52);
            return c0ng52;
        }
        return c0ng5;
    }

    public static void LJ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LIZ == null) {
            c0ng5LIZJ.LIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static void LJI(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LIZJ == null) {
            c0ng5LIZJ.LIZJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static void LJIIIIZZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LJI == null) {
            c0ng5LIZJ.LJI = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static void LJIIJ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LJ == null) {
            c0ng5LIZJ.LJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    public static void LJIIJJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Long> map = LIZIZ;
        if (!map.containsKey(key)) {
            map.put(key, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static C0NG5 LIZIZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        return new C0NG5(c0ng5LIZJ.LIZ, c0ng5LIZJ.LIZIZ, c0ng5LIZJ.LIZJ, c0ng5LIZJ.LIZLLL, c0ng5LIZJ.LJ, c0ng5LIZJ.LJFF, c0ng5LIZJ.LJI, c0ng5LIZJ.LJII, c0ng5LIZJ.LJIIIIZZ);
    }

    public static void LIZLLL(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LIZIZ == null && c0ng5LIZJ.LIZ != null) {
            c0ng5LIZJ.LIZIZ = Long.valueOf(System.currentTimeMillis());
            c0ng5LIZJ.LJIIIIZZ |= 2;
        }
    }

    public static void LJFF(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LIZLLL == null && c0ng5LIZJ.LIZJ != null) {
            c0ng5LIZJ.LIZLLL = Long.valueOf(System.currentTimeMillis());
            c0ng5LIZJ.LJIIIIZZ |= 4;
        }
    }

    public static void LJII(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LJII == null && c0ng5LIZJ.LJI != null) {
            c0ng5LIZJ.LJII = Long.valueOf(System.currentTimeMillis());
            c0ng5LIZJ.LJIIIIZZ |= 16;
        }
    }

    public static void LJIIIZ(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        C0NG5 c0ng5LIZJ = LIZJ(page);
        if (c0ng5LIZJ.LJFF == null && c0ng5LIZJ.LJ != null) {
            c0ng5LIZJ.LJFF = Long.valueOf(System.currentTimeMillis());
            c0ng5LIZJ.LJIIIIZZ |= 8;
        }
    }
}
