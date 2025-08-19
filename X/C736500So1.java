package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0So1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736500So1 {
    public static final C736500So1 LJI = new C736500So1(0, 0, 0, 0, 0, 0);
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736500So1)) {
            return false;
        }
        C736500So1 c736500So1 = (C736500So1) obj;
        return this.LIZ == c736500So1.LIZ && this.LIZIZ == c736500So1.LIZIZ && this.LIZJ == c736500So1.LIZJ && this.LIZLLL == c736500So1.LIZLLL && this.LJ == c736500So1.LJ && this.LJFF == c736500So1.LJFF;
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", leftMargin=");
        sb.append(this.LIZJ);
        sb.append(", topMargin=");
        sb.append(this.LIZLLL);
        sb.append(", rightMargin=");
        sb.append(this.LJ);
        sb.append(", bottomMargin=");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C736500So1(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
