package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129790fOg {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public String LJFF;
    public final Object LJI;
    public final Integer LJII;
    public boolean LJIIIIZZ;
    public C1132990fTq LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final String LIZ() {
        C1133000fTr c1133000fTrLJ;
        C1133020fTt c1133020fTtLJFF;
        C1132930fTk c1132930fTkLJIIIIZZ;
        String strLIZ;
        C1132990fTq c1132990fTq = this.LJIIIZ;
        if (c1132990fTq == null || (c1133000fTrLJ = c1132990fTq.LJ()) == null || (c1133020fTtLJFF = c1133000fTrLJ.LJFF()) == null || (c1132930fTkLJIIIIZZ = c1133020fTtLJFF.LJIIIIZZ()) == null || (strLIZ = c1132930fTkLJIIIIZZ.LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public C1129790fOg(boolean z, boolean z2, String animationText, String centerText, Object extraConfig, Integer num, int i) {
        boolean z3;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? false : z2;
        int i2 = (i & 8) != 0 ? 2 : 0;
        animationText = (i & 16) != 0 ? "" : animationText;
        centerText = (i & 32) != 0 ? "" : centerText;
        extraConfig = (i & 64) != 0 ? "" : extraConfig;
        num = (i & 128) != 0 ? -1 : num;
        Intrinsics.checkNotNullParameter(animationText, "animationText");
        Intrinsics.checkNotNullParameter(centerText, "centerText");
        Intrinsics.checkNotNullParameter(extraConfig, "extraConfig");
        this.LIZ = z3;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i2;
        this.LJ = animationText;
        this.LJFF = centerText;
        this.LJI = extraConfig;
        this.LJII = num;
    }
}
