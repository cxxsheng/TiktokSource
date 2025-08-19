package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377781Hvp {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public InterfaceC2377831Hvu LJIIJ;

    public final String toString() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        int i = this.LIZJ;
        String str = "CLOSE";
        if (i == 0) {
            strRelease = "CLOSE";
        } else if (i == 1) {
            strRelease = "VSYNC";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UN_KNOW_");
            sb2.append(i);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        int i2 = this.LJ;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    str = "HEAD_AFTER";
                }
            } else {
                str = "HEAD";
            }
        } else {
            str = "EXCEPT_BEFORE";
        }
        sb.append(str);
        sb.append(", ");
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append(this.LJI);
        sb.append(", ");
        sb.append(this.LJII);
        sb.append(", ");
        sb.append(this.LJIIIIZZ);
        sb.append(", ");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2377781Hvp(C2377811Hvs c2377811Hvs) {
        this.LIZ = c2377811Hvs.LIZ;
        this.LIZIZ = c2377811Hvs.LIZIZ;
        int i = c2377811Hvs.LJ;
        this.LJ = i;
        this.LJFF = c2377811Hvs.LJFF;
        this.LIZJ = (i < 1 || i > 3 || c2377811Hvs.LIZJ != 1) ? 0 : 1;
        this.LIZLLL = c2377811Hvs.LIZLLL;
        this.LJI = c2377811Hvs.LJI;
        this.LJII = c2377811Hvs.LJII;
        this.LJIIIIZZ = c2377811Hvs.LJIIIIZZ;
        this.LJIIIZ = c2377811Hvs.LJIIIZ;
    }
}
