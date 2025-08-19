package X;

import java.util.HashMap;

/* renamed from: X.08Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2127608Fb {
    public static HashMap<Long, Long> LIZ;
    public static HashMap<Long, Long> LIZIZ;

    public static void LIZ(long j) {
        if (j <= 0) {
            return;
        }
        HashMap<Long, Long> map = LIZ;
        if (map != null) {
            map.remove(Long.valueOf(j));
        }
        HashMap<Long, Long> map2 = LIZIZ;
        if (map2 != null) {
            map2.remove(Long.valueOf(j));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZIZ(long r9) {
        /*
            r7 = 0
            int r0 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r0 > 0) goto L7
            return r7
        L7:
            java.util.HashMap<java.lang.Long, java.lang.Long> r1 = X.C2127608Fb.LIZ
            r6 = 1
            if (r1 == 0) goto L59
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            boolean r0 = r1.containsKey(r0)
            if (r0 != r6) goto L59
            java.util.HashMap<java.lang.Long, java.lang.Long> r1 = X.C2127608Fb.LIZ
            if (r1 == 0) goto L70
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L70
            long r4 = r0.longValue()
        L2a:
            java.util.HashMap<java.lang.Long, java.lang.Long> r1 = X.C2127608Fb.LIZIZ
            if (r1 == 0) goto L73
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            boolean r0 = r1.containsKey(r0)
            if (r0 != r6) goto L73
            java.util.HashMap<java.lang.Long, java.lang.Long> r1 = X.C2127608Fb.LIZIZ
            if (r1 == 0) goto L73
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L73
            long r2 = r0.longValue()
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L73
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 - r0
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 < 0) goto L73
            return r7
        L59:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L70
            long r4 = r0.LLLJIL(r9)     // Catch: java.lang.Exception -> L64
            goto L2a
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.lvt.lvt9"
            java.lang.String r2 = "grep4stpro2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L70:
            r4 = 0
            goto L2a
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2127608Fb.LIZIZ(long):long");
    }

    public static void LIZJ(long j, long j2, long j3) {
        if (j <= 0) {
            return;
        }
        if (j2 >= 0) {
            if (LIZ == null) {
                LIZ = new HashMap<>();
            }
            HashMap<Long, Long> map = LIZ;
            if (map != null) {
                map.put(Long.valueOf(j), Long.valueOf(j2));
            }
        }
        if (j3 >= 0) {
            if (LIZIZ == null) {
                LIZIZ = new HashMap<>();
            }
            HashMap<Long, Long> map2 = LIZIZ;
            if (map2 != null) {
                map2.put(Long.valueOf(j), Long.valueOf(j3));
            }
        }
    }
}
