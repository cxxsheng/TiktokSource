package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.186Z, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C186Z {
    public static void LIZ(int i, int i2, String str, boolean z) {
        if (z) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(")");
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(long j, long j2, String str, boolean z) {
        if (z) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(")");
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }
}
