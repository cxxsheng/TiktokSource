package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1I1P, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1P {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final float LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[");
        sb2.append(LIZ(this.LIZ));
        sb2.append("]: ");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(this.LIZIZ);
        sb.append(" inter: ");
        sb.append(this.LIZJ);
        sb.append(" SBStart: ");
        sb.append(this.LIZLLL);
        sb.append(" SBTime: ");
        sb.append(this.LJ);
        sb.append(" LBRatio: ");
        sb.append(this.LJFF);
        sb.append(" LBRising: ");
        sb.append(this.LJI);
        sb.append(" LBPeriod: ");
        sb.append(this.LJII);
        sb.append(" LBCount: ");
        sb.append(this.LJIIIIZZ);
        sb.append(" Scene: ");
        sb.append(this.LJIIIZ);
        return sb.toString();
    }

    public C1I1P(C1I1Q c1i1q) {
        this.LIZ = c1i1q.LIZ;
        this.LIZIZ = c1i1q.LIZIZ;
        this.LIZJ = c1i1q.LIZJ;
        this.LIZLLL = c1i1q.LIZLLL;
        this.LJ = c1i1q.LJ;
        this.LJFF = c1i1q.LJFF;
        this.LJI = c1i1q.LJI;
        this.LJII = c1i1q.LJII;
        this.LJIIIIZZ = c1i1q.LJIIIIZZ;
        this.LJIIIZ = c1i1q.LJIIIZ;
    }

    public static String LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("other-");
                        sb.append(i);
                        return StringBuilderCache.release(sb);
                    }
                    return "LIVE";
                }
                return "BOOT";
            }
            return "GLOBAL";
        }
        return "NONE";
    }
}
