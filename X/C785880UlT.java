package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0UlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785880UlT {
    public static final /* synthetic */ int LIZJ = 0;
    public float LIZ;
    public float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785880UlT)) {
            return false;
        }
        C785880UlT c785880UlT = (C785880UlT) obj;
        return Float.compare(this.LIZ, c785880UlT.LIZ) == 0 && Float.compare(this.LIZIZ, c785880UlT.LIZIZ) == 0;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C785880UlT(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
