package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FJU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJU {
    public static final long LIZIZ = C0FJT.LIZ(0, 0);
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;

    public static final int LIZ(long j) {
        return (int) (j & 4294967295L);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LIZIZ(this.LIZ);
    }

    public /* synthetic */ C0FJU(long j) {
        this.LIZ = j;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0FJU) || j != ((C0FJU) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextRange(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append(LIZ(j));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
