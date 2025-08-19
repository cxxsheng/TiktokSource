package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.04Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1143804Sr {
    public static final Map<Long, Long> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;
    public static long LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021 A[PHI: r10
      0x0021: PHI (r10v3 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:9:0x001f, B:7:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(long r21) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1143804Sr.LIZIZ(long):boolean");
    }

    public static void LIZ(long j, long j2) {
        long jLongValue;
        Map<Long, Long> map = LIZ;
        Long lValueOf = Long.valueOf(j);
        Long l = (Long) ((LinkedHashMap) map).get(Long.valueOf(j));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0 + j2;
        }
        map.put(lValueOf, Long.valueOf(jLongValue));
    }
}
