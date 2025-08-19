package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Puv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664340Puv {
    public final int LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C664340Puv)) {
            return false;
        }
        C664340Puv c664340Puv = (C664340Puv) obj;
        return this.LIZ == c664340Puv.LIZ && this.LIZIZ == c664340Puv.LIZIZ && this.LIZJ == c664340Puv.LIZJ && this.LIZLLL == c664340Puv.LIZLLL && this.LJ == c664340Puv.LJ && this.LJFF == c664340Puv.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeatItemUIContainerParams[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append(this.LJ);
        sb.append(", ");
        sb.append(this.LJFF);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C664340Puv(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
