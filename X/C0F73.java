package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F73, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F73 {
    public static final long LIZIZ = (Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L);
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;

    public static String LIZJ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransformOrigin(packedValue=");
        sb.append(j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LIZJ(this.LIZ);
    }

    public /* synthetic */ C0F73(long j) {
        this.LIZ = j;
    }

    public static final float LIZ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float LIZIZ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0F73) || j != ((C0F73) obj).LIZ) {
            return false;
        }
        return true;
    }
}
