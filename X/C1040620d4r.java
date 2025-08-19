package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0d4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040620d4r {
    public static final Map<String, C1040630d4s> LIZ = new LinkedHashMap();

    public static void LJ(String str, boolean z) {
        if (str == null) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
        C1040630d4s c1040630d4s = (C1040630d4s) linkedHashMap.get(str);
        if (c1040630d4s != null && c1040630d4s.LIZIZ == 0) {
            C1040630d4s c1040630d4s2 = (C1040630d4s) linkedHashMap.get(str);
            if (c1040630d4s2 != null) {
                c1040630d4s2.LIZIZ = System.currentTimeMillis();
            }
            C1040630d4s c1040630d4s3 = (C1040630d4s) linkedHashMap.get(str);
            if (c1040630d4s3 != null) {
                c1040630d4s3.LJIIIZ = z;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040620d4r.LIZ(java.lang.String, boolean):java.util.Map");
    }

    public static void LIZIZ(Integer num, Integer num2, Integer num3, String str) {
        if (str == null) {
            return;
        }
        Map<String, C1040630d4s> map = LIZ;
        map.remove(str);
        C1040630d4s c1040630d4s = new C1040630d4s();
        if (num != null && num.intValue() != 0) {
            c1040630d4s.LJI = num.intValue();
        }
        if (num2 != null && num2.intValue() != 0) {
            c1040630d4s.LJII = num2.intValue();
        }
        if (num3 != null && num3.intValue() != -1) {
            c1040630d4s.LJIIIIZZ = num3.intValue();
        }
        map.put(str, c1040630d4s);
    }

    public static void LIZLLL(String str, Integer num, Integer num2, boolean z, int i) {
        if ((i & 2) != 0) {
            num = 0;
        }
        if ((i & 4) != 0) {
            num2 = 0;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if (str != null) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_comment_feed");
                str = StringBuilderCache.release(sb);
            }
            Map<String, C1040630d4s> map = LIZ;
            map.remove(str);
            C1040630d4s c1040630d4s = new C1040630d4s();
            c1040630d4s.LIZIZ = System.currentTimeMillis();
            if (num != null && num.intValue() != 0) {
                c1040630d4s.LJI = num.intValue();
            }
            if (num2 != null && num2.intValue() != 0) {
                c1040630d4s.LJII = num2.intValue();
            }
            map.put(str, c1040630d4s);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f A[PHI: r1
      0x009f: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:21:0x0044, B:50:0x0094, B:45:0x0084, B:53:0x0099, B:54:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r6, java.lang.String r7, X.C964400b5v r8, java.lang.String r9, boolean r10, java.lang.Integer r11, int r12) {
        /*
            r0 = r12 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r8 = r1
        L6:
            r0 = r12 & 8
            if (r0 == 0) goto Lb
            r9 = r1
        Lb:
            r0 = r12 & 16
            r5 = 0
            if (r0 == 0) goto L11
            r10 = 0
        L11:
            r0 = r12 & 32
            if (r0 == 0) goto L16
            r11 = r1
        L16:
            if (r10 == 0) goto L28
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = "_comment_feed"
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L28:
            java.util.Map<java.lang.String, X.0d4s> r0 = X.C1040620d4r.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r6 = r0.get(r6)
            X.0d4s r6 = (X.C1040630d4s) r6
            if (r6 == 0) goto L76
            long r3 = r6.LIZLLL
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L76
            r6.LIZ = r7
            long r3 = java.lang.System.currentTimeMillis()
            r6.LIZLLL = r3
            if (r8 == 0) goto L9f
            java.lang.Integer r0 = r8.LIZ
            if (r0 == 0) goto L87
            int r0 = r0.intValue()
            if (r0 != 0) goto L87
        L50:
            java.lang.Integer r0 = r8.LIZIZ
            if (r0 == 0) goto L77
            int r0 = r0.intValue()
            if (r0 != 0) goto L77
        L5a:
            java.lang.Long r0 = r8.LIZJ
            if (r0 == 0) goto L97
            long r3 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L97
        L66:
            if (r11 == 0) goto L72
            r1 = 2
            int r0 = r11.intValue()
            if (r0 == r1) goto L70
            r5 = 1
        L70:
            r6.LJIIJ = r5
        L72:
            if (r9 == 0) goto L76
            r6.LJFF = r9
        L76:
            return
        L77:
            java.lang.Integer r0 = r8.LIZIZ
            if (r0 == 0) goto L84
            java.lang.Integer r0 = r8.LIZIZ
            int r0 = r0.intValue()
            r6.LJII = r0
            goto L5a
        L84:
            if (r8 == 0) goto L9f
            goto L5a
        L87:
            java.lang.Integer r0 = r8.LIZ
            if (r0 == 0) goto L94
            java.lang.Integer r0 = r8.LIZ
            int r0 = r0.intValue()
            r6.LJI = r0
            goto L50
        L94:
            if (r8 == 0) goto L9f
            goto L50
        L97:
            java.lang.Long r0 = r8.LIZJ
            if (r0 == 0) goto L9f
            long r1 = r0.longValue()
        L9f:
            r6.LJ = r1
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040620d4r.LIZJ(java.lang.String, java.lang.String, X.0b5v, java.lang.String, boolean, java.lang.Integer, int):void");
    }
}
