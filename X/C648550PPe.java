package X;

import O.O;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648550PPe {
    public static String LIZ(long j) {
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "musicPack", str, Long.valueOf(j), str, "lyrics", str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0038 A[PHI: r2 r4
      0x0038: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:11:0x0020, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v2 java.lang.String) binds: [B:11:0x0020, B:13:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(long r10, java.lang.String r12) {
        /*
            r4 = r12
            if (r4 == 0) goto L48
            int r0 = r4.length()
            r6 = 0
            r3 = 1
            if (r0 <= 0) goto L48
            r0 = 1
            r9 = 0
            if (r0 == 0) goto L48
            java.lang.String r5 = "/"
            r8 = 6
            r7 = r6
            int r2 = kotlin.text.StringsKt.lastIndexOf$default(r4, r5, r6, r7, r8, r9)
            java.lang.String r1 = "substring(...)"
            if (r2 < 0) goto L48
            int r0 = r4.length()
            int r0 = r0 - r3
            if (r2 != r0) goto L38
            int r0 = r4.length()
            int r0 = r0 - r3
            java.lang.String r4 = r4.substring(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            java.lang.String r5 = "/"
            r8 = 6
            r7 = r6
            int r2 = kotlin.text.StringsKt.lastIndexOf$default(r4, r5, r6, r7, r8, r9)
            if (r2 < 0) goto L48
        L38:
            int r0 = r4.length()
            if (r2 >= r0) goto L48
            int r0 = r2 + 1
            java.lang.String r0 = r4.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L48:
            java.lang.String r0 = java.lang.String.valueOf(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C648550PPe.LIZIZ(long, java.lang.String):java.lang.String");
    }
}
