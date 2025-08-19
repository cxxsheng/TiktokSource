package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0Rri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713310Rri {
    public int[] LIZ;
    public String[] LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public final String LJIIIZ = "";
    public final Boolean LJIILLIIL = Boolean.FALSE;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEFilterEffectOp{mEffectIndexes=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", mStartTimePoint=");
        sb.append(this.LIZJ);
        sb.append(", mOp=");
        sb.append(this.LJI);
        sb.append(", mReverse=");
        sb.append(this.LJII);
        sb.append(", mColor=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mResource='");
        sb.append(this.LJIIJ);
        sb.append('\'');
        sb.append(", mName='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append(", mKey='");
        sb.append(this.LJIIJJI);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C713310Rri LIZIZ(long j) {
        C713310Rri c713310Rri = new C713310Rri();
        c713310Rri.LJI = 1;
        c713310Rri.LIZJ = j;
        return c713310Rri;
    }

    public static C713310Rri LIZ(long j, String str) {
        C713310Rri c713310Rri = new C713310Rri();
        c713310Rri.LJI = 0;
        if (str == null) {
            str = "";
        }
        c713310Rri.LJIIJ = str;
        c713310Rri.LIZJ = j;
        return c713310Rri;
    }
}
