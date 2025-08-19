package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692560u2N {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(X.C1692780u2j r7) {
        /*
            java.lang.String r4 = ""
            if (r7 != 0) goto L5
            return r4
        L5:
            java.lang.Integer r1 = r7.LIZ
            r3 = 2
            r2 = 1
            if (r1 == 0) goto L62
            int r0 = r1.intValue()
            if (r0 != r2) goto L59
            java.lang.String r5 = "¥"
        L13:
            java.lang.Integer r0 = r7.LIZ
            if (r0 == 0) goto L57
            int r0 = r0.intValue()
            if (r0 != r2) goto L57
            r6 = 1
        L1e:
            java.lang.Integer r1 = r7.LIZ
            if (r1 == 0) goto L38
            int r0 = r1.intValue()
            if (r0 != r2) goto L3d
            long r0 = r7.LJIIIZ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            r0 = 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r4 = LIZJ(r1, r0)
        L38:
            java.lang.String r0 = LIZ(r6, r5, r4)
            return r0
        L3d:
            int r0 = r1.intValue()
            if (r0 != r3) goto L38
            long r3 = r7.LJIIIZ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L50
            java.lang.String r4 = java.lang.String.valueOf(r3)
            goto L38
        L50:
            long r0 = r7.LIZJ
            java.lang.String r4 = java.lang.String.valueOf(r0)
            goto L38
        L57:
            r6 = 2
            goto L1e
        L59:
            int r0 = r1.intValue()
            if (r0 != r3) goto L62
            java.lang.String r5 = "钻"
            goto L13
        L62:
            r5 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692560u2N.LIZIZ(X.0u2j):java.lang.String");
    }

    public static String LIZJ(Number number, Number number2) {
        float fFloatValue = number.floatValue() / number2.floatValue();
        if (fFloatValue % 1 == 0.0f) {
            return String.valueOf((int) fFloatValue);
        }
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static String LIZ(int i, String str, String str2) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }
}
