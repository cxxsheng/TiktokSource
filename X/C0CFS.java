package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CFS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFS {
    public final int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CFS)) {
            return false;
        }
        C0CFS c0cfs = (C0CFS) obj;
        return this.LIZ == c0cfs.LIZ && this.LIZIZ == c0cfs.LIZIZ && this.LIZJ == c0cfs.LIZJ && this.LIZLLL == c0cfs.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentUIContainerParams[");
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

    public C0CFS(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
