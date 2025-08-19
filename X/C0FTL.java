package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTL {
    public final String LIZ;
    public final String LIZIZ;
    public final C0FTJ LIZJ;
    public final float LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Integer LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final C1EDX LJIIJJI;
    public final boolean LJIIL;
    public final C0FTX LJIILIIL;

    public C0FTL() {
        this(null, null, null, null, false, 0, null, null, 32767);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FTL)) {
            return false;
        }
        C0FTL c0ftl = (C0FTL) obj;
        return Intrinsics.areEqual(this.LIZ, c0ftl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ftl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ftl.LIZJ) && Float.compare(this.LIZLLL, c0ftl.LIZLLL) == 0 && this.LJ == c0ftl.LJ && Intrinsics.areEqual(this.LJFF, c0ftl.LJFF) && this.LJI == c0ftl.LJI && this.LJII == c0ftl.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0ftl.LJIIIIZZ) && this.LJIIIZ == c0ftl.LJIIIZ && this.LJIIJ == c0ftl.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0ftl.LJIIJJI) && this.LJIIL == c0ftl.LJIIL && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LJIILIIL, c0ftl.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0FTJ c0ftj = this.LIZJ;
        int iHashCode2 = (((((((((((iHashCode + (c0ftj == null ? 0 : c0ftj.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIIIZ) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        C1EDX c1edx = this.LJIIJJI;
        int iHashCode4 = (((iHashCode3 + (c1edx == null ? 0 : c1edx.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31 * 31;
        C0FTX c0ftx = this.LJIILIIL;
        return iHashCode4 + (c0ftx != null ? c0ftx.hashCode() : 0);
    }

    public final String toString() {
        return "KmpDuxDialogSpec(parentContainerHeightVp=" + this.LIZ + ", parentContainerWidthVp=" + this.LIZIZ + ", parentContainerBorderRadius=" + this.LIZJ + ", bgOpacityValue=" + this.LIZLLL + ", needAdaptLargeScreen=" + this.LJ + ", bgColor=" + this.LJFF + ", needBackGround=" + this.LJI + ", needOnBackPressedClose=" + this.LJII + ", enterTransitionTime=" + this.LJIIIIZZ + ", dialogAlignment=" + this.LJIIIZ + ", canTouchOutSide=" + this.LJIIJ + ", lifecycleCallback=" + this.LJIIJJI + ", isAutoHeight=" + this.LJIIL + ", observer=null, duxDialogConfig=" + this.LJIILIIL + ')';
    }

    public C0FTL(String parentContainerHeightVp, String str, C0FTJ c0ftj, String str2, boolean z, int i, C1EDX c1edx, C0FTX c0ftx, int i2) {
        float f;
        boolean z2;
        boolean z3;
        Integer num;
        boolean z4;
        boolean z5;
        C0FTJ c0ftj2 = c0ftj;
        String bgColor = str2;
        boolean z6 = z;
        int i3 = i;
        C1EDX c1edx2 = c1edx;
        C0FTX c0ftx2 = c0ftx;
        parentContainerHeightVp = (i2 & 1) != 0 ? "100%" : parentContainerHeightVp;
        String parentContainerWidthVp = (i2 & 2) == 0 ? str : "100%";
        c0ftj2 = (i2 & 4) != 0 ? null : c0ftj2;
        if ((i2 & 8) != 0) {
            f = 0.3f;
        } else {
            f = 0.0f;
        }
        if ((i2 & 16) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        bgColor = (i2 & 32) != 0 ? "#000000" : bgColor;
        z6 = (i2 & 64) != 0 ? true : z6;
        if ((i2 & 128) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i2 & 256) != 0) {
            num = 300;
        } else {
            num = null;
        }
        i3 = (i2 & 512) != 0 ? 1 : i3;
        if ((i2 & 1024) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        c1edx2 = (i2 & 2048) != 0 ? null : c1edx2;
        if ((i2 & 4096) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0ftx2 = (i2 & 16384) != 0 ? null : c0ftx2;
        Intrinsics.checkNotNullParameter(parentContainerHeightVp, "parentContainerHeightVp");
        Intrinsics.checkNotNullParameter(parentContainerWidthVp, "parentContainerWidthVp");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        this.LIZ = parentContainerHeightVp;
        this.LIZIZ = parentContainerWidthVp;
        this.LIZJ = c0ftj2;
        this.LIZLLL = f;
        this.LJ = z2;
        this.LJFF = bgColor;
        this.LJI = z6;
        this.LJII = z3;
        this.LJIIIIZZ = num;
        this.LJIIIZ = i3;
        this.LJIIJ = z4;
        this.LJIIJJI = c1edx2;
        this.LJIIL = z5;
        this.LJIILIIL = c0ftx2;
    }
}
