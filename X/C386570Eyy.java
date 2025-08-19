package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386570Eyy {
    public static final long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    static {
        float f = 0;
        C386580Eyz.LIZ(f, f);
        LIZIZ = C386580Eyz.LIZ(Float.NaN, Float.NaN);
    }

    public final String toString() {
        long j = this.LIZ;
        if (j != LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append((Object) C386750EzG.LIZJ(LIZ(j)));
            sb.append(", ");
            sb.append((Object) C386750EzG.LIZJ(LIZIZ(j)));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return "DpOffset.Unspecified";
    }

    public /* synthetic */ C386570Eyy(long j) {
        this.LIZ = j;
    }

    public static final float LIZ(long j) {
        if (j != LIZIZ) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        "DpOffset is unspecified".toString();
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public static final float LIZIZ(long j) {
        if (j != LIZIZ) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        "DpOffset is unspecified".toString();
        throw new IllegalStateException("DpOffset is unspecified");
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C386570Eyy) || j != ((C386570Eyy) obj).LIZ) {
            return false;
        }
        return true;
    }
}
