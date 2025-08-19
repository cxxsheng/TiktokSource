package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Q59, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q59 {
    public final int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q59)) {
            return false;
        }
        C0Q59 c0q59 = (C0Q59) obj;
        return this.LIZ == c0q59.LIZ && this.LIZIZ == c0q59.LIZIZ && this.LIZJ == c0q59.LIZJ && this.LIZLLL == c0q59.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanvasUIContainerParams[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0Q59(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
