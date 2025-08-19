package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777420wFF {
    public float LIZ;
    public float LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;

    public C1777420wFF() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777420wFF)) {
            return false;
        }
        C1777420wFF c1777420wFF = (C1777420wFF) obj;
        return Float.compare(this.LIZ, c1777420wFF.LIZ) == 0 && Float.compare(this.LIZIZ, c1777420wFF.LIZIZ) == 0 && Float.compare(this.LIZJ, c1777420wFF.LIZJ) == 0 && Float.compare(this.LIZLLL, c1777420wFF.LIZLLL) == 0 && Float.compare(this.LJ, c1777420wFF.LJ) == 0 && Float.compare(this.LJFF, c1777420wFF.LJFF) == 0;
    }

    public final int hashCode() {
        return (((((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{translate=(");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append("), scale=(");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append("), intrinsicScale=(");
        sb.append(this.LJ);
        sb.append(", ");
        sb.append(this.LJFF);
        sb.append(")}");
        return StringBuilderCache.release(sb);
    }

    public C1777420wFF(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = 0.0f;
        this.LIZJ = 1.0f;
        this.LIZLLL = 1.0f;
        this.LJ = 1.0f;
        this.LJFF = 1.0f;
    }
}
