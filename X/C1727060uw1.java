package X;

import android.text.TextUtils;
import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727060uw1 {
    public static final LruCache<String, C1744800vOd> LIZ = new LruCache<>(100);

    public static C1744800vOd LIZIZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return LIZ.get(uuid);
    }

    public static C1744800vOd LIZ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        LruCache<String, C1744800vOd> lruCache = LIZ;
        C1744800vOd c1744800vOd = lruCache.get(uuid);
        if (c1744800vOd == null) {
            C1744800vOd c1744800vOd2 = new C1744800vOd();
            lruCache.put(uuid, c1744800vOd2);
            return c1744800vOd2;
        }
        return c1744800vOd;
    }

    public static void LIZJ(String str, C1744800vOd params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str != null && !TextUtils.isEmpty(str)) {
            LIZ.put(str, params);
        }
    }

    public static void LIZLLL(String str, Long l, Long l2, boolean z, Double d) {
        if (str != null && !TextUtils.isEmpty(str)) {
            C1744800vOd c1744800vOdLIZ = LIZ(str);
            c1744800vOdLIZ.LIZ = l;
            c1744800vOdLIZ.LJ = l2;
            c1744800vOdLIZ.LJIILJJIL = z;
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l3 = c1744800vOdLIZ.LIZ;
                Intrinsics.checkNotNull(l3);
                c1744800vOdLIZ.LJFF = Long.valueOf(jCurrentTimeMillis - l3.longValue());
                Long l4 = c1744800vOdLIZ.LIZIZ;
                if (l4 != null) {
                    Intrinsics.checkNotNull(l4);
                    long jLongValue = l4.longValue();
                    Long l5 = c1744800vOdLIZ.LIZ;
                    Intrinsics.checkNotNull(l5);
                    if (jLongValue > l5.longValue()) {
                        Long l6 = c1744800vOdLIZ.LIZIZ;
                        Intrinsics.checkNotNull(l6);
                        long jLongValue2 = l6.longValue();
                        Long l7 = c1744800vOdLIZ.LIZ;
                        Intrinsics.checkNotNull(l7);
                        c1744800vOdLIZ.LIZJ = Long.valueOf(jLongValue2 - l7.longValue());
                    }
                }
            }
            c1744800vOdLIZ.LJI = d;
            c1744800vOdLIZ.LJII = d;
            LIZJ(str, c1744800vOdLIZ);
        }
    }
}
