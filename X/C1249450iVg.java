package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0iVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249450iVg {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.StackTraceElement[] r5) {
        /*
            if (r5 == 0) goto L88
            int r0 = r5.length
            if (r0 <= 0) goto L88
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r0 = r5.length
            int r0 = r0 * 30
            r3.<init>(r0)
            r4 = 0
            r2 = 0
        Lf:
            int r0 = r5.length
            if (r2 >= r0) goto L83
            r0 = 40
            if (r2 > r0) goto L83
            if (r2 != 0) goto L71
            r0 = r5[r4]
            java.lang.String r1 = r0.getMethodName()
            java.lang.String r0 = "getThreadStackTrace"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L6e
        L26:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "\tat "
            r1.append(r0)
            r0 = r5[r2]
            java.lang.String r0 = r0.getClassName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.append(r0)
            java.lang.String r0 = "."
            r3.append(r0)
            r0 = r5[r2]
            java.lang.String r0 = r0.getMethodName()
            r3.append(r0)
            java.lang.String r0 = "("
            r3.append(r0)
            r0 = r5[r2]
            java.lang.String r0 = r0.getFileName()
            r3.append(r0)
            java.lang.String r0 = ":"
            r3.append(r0)
            r0 = r5[r2]
            int r0 = r0.getLineNumber()
            r3.append(r0)
            java.lang.String r0 = ")\n"
            r3.append(r0)
        L6e:
            int r2 = r2 + 1
            goto Lf
        L71:
            r0 = 1
            if (r2 != r0) goto L26
            r0 = r5[r0]
            java.lang.String r1 = r0.getMethodName()
            java.lang.String r0 = "getStackTrace"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L26
            goto L6e
        L83:
            java.lang.String r0 = r3.toString()
            return r0
        L88:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "stackTraceElements must not be null or empty"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1249450iVg.LIZIZ(java.lang.StackTraceElement[]):java.lang.String");
    }

    public static String LIZ(int i, Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            i2++;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\tat ");
            sb2.append(stackTraceElement.getClassName());
            sb.append(StringBuilderCache.release(sb2));
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(stackTraceElement.getLineNumber());
            sb.append(")\n");
            if (i2 > i) {
                break;
            }
        }
        return sb.toString();
    }
}
