package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F8G, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8G {
    public static final long LIZ = C0F8H.LIZ(0.0f, 0.0f);
    public static final /* synthetic */ int LIZIZ = 0;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public static final float LIZIZ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float LIZJ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String LIZLLL(long j) {
        boolean z;
        if (LIZIZ(j) == LIZJ(j)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CornerRadius.circular(");
            sb.append(C372580EcP.LIZ(LIZIZ(j)));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CornerRadius.elliptical(");
        sb2.append(C372580EcP.LIZ(LIZIZ(j)));
        sb2.append(", ");
        sb2.append(C372580EcP.LIZ(LIZJ(j)));
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }
}
