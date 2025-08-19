package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777180wEr {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;

    public C1777180wEr() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1777180wEr)) {
            return false;
        }
        C1777180wEr c1777180wEr = (C1777180wEr) obj;
        return this.LIZ == c1777180wEr.LIZ && this.LIZIZ == c1777180wEr.LIZIZ && this.LIZJ == c1777180wEr.LIZJ && this.LIZLLL == c1777180wEr.LIZLLL && this.LJ == c1777180wEr.LJ && this.LJFF == c1777180wEr.LJFF && this.LJI == c1777180wEr.LJI && this.LJII == c1777180wEr.LJII;
    }

    public final int hashCode() {
        return (((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{canvas:w=");
        sb.append(this.LIZ);
        sb.append(",h=");
        sb.append(this.LIZIZ);
        sb.append(",marginTop=");
        sb.append(this.LIZJ);
        sb.append(", crop:w=");
        sb.append(this.LIZLLL);
        sb.append(",h=");
        sb.append(this.LJ);
        sb.append(",marginTop=");
        sb.append(this.LJFF);
        sb.append("}, originImage:w=");
        sb.append(this.LJI);
        sb.append(",h=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1777180wEr(int i) {
        this(0, 0, 0, 0, 0, 0, 0, 0);
    }

    public C1777180wEr(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = C1770520w47.LIZ(i4, i5, i, i2, false);
    }
}
