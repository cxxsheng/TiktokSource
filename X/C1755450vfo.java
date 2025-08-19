package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1755450vfo {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final double LJIIIIZZ;
    public final int LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Clip: clipType");
        sb.append(this.LIZIZ);
        sb.append(" path=");
        sb.append(this.LIZJ);
        sb.append(" seqin=");
        sb.append(this.LJ);
        sb.append(" seqout=");
        sb.append(this.LJFF);
        sb.append(" trimIn=");
        sb.append(this.LJI);
        sb.append(" trimOut=");
        sb.append(this.LJII);
        sb.append(" speed=");
        sb.append(this.LJIIIIZZ);
        sb.append(" clipRotate=");
        sb.append(this.LJIIIZ);
        return StringBuilderCache.release(sb);
    }

    public C1755450vfo(int i, int i2, String str, int i3, int i4, int i5, int i6, int i7, double d, int i8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = d;
        this.LIZJ = str;
        this.LJIIIZ = i8;
    }
}
