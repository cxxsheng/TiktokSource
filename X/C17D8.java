package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.17D8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17D8 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17D8)) {
            return false;
        }
        C17D8 c17d8 = (C17D8) obj;
        return this.LIZ == c17d8.LIZ && this.LIZIZ == c17d8.LIZIZ && this.LIZJ == c17d8.LIZJ && this.LIZLLL == c17d8.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width = ");
        sb.append(this.LIZ);
        sb.append(", height = ");
        sb.append(this.LIZIZ);
        sb.append(", topMargin = ");
        sb.append(this.LIZJ);
        sb.append(", leftMargin = ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C17D8(int i, int i2, int i3, int i4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
    }
}
