package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.134M, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C134M implements InterfaceC1013140cMX {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    @Override // X.InterfaceC1013140cMX
    public final float LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1013140cMX
    public final float LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1013140cMX
    public final float LIZJ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerfLevelImpl(instantValue=");
        sb.append(this.LIZ);
        sb.append(", recentValue=");
        sb.append(this.LIZIZ);
        sb.append(", stableValue=");
        sb.append(this.LIZJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C134M) {
                C134M c134m = (C134M) obj;
                if (Float.compare(this.LIZ, c134m.LIZ) == 0 && Float.compare(this.LIZIZ, c134m.LIZIZ) == 0 && Float.compare(this.LIZJ, c134m.LIZJ) == 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public C134M(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
