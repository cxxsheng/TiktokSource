package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325231FtG implements InterfaceC374080Eep {
    public final String LIZ;
    public final C1019010cW0 LIZIZ;
    public final C1478905js LIZJ;
    public final C504560Jjn LIZLLL;
    public final C1AAE LJ;
    public final C2039707s8 LJFF;
    public final C678480Qcd LJI;
    public final C550980LcT LJII;
    public final String LJIIIIZZ;
    public final C1018870cVm LJIIIZ;
    public final C037V LJIIJ;

    public C2325231FtG() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325231FtG)) {
            return false;
        }
        C2325231FtG c2325231FtG = (C2325231FtG) obj;
        return Intrinsics.areEqual(this.LIZ, c2325231FtG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2325231FtG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2325231FtG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2325231FtG.LIZLLL) && Intrinsics.areEqual(this.LJ, c2325231FtG.LJ) && Intrinsics.areEqual(this.LJFF, c2325231FtG.LJFF) && Intrinsics.areEqual(this.LJI, c2325231FtG.LJI) && Intrinsics.areEqual(this.LJII, c2325231FtG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2325231FtG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2325231FtG.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2325231FtG.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1019010cW0 c1019010cW0 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1019010cW0 == null ? 0 : c1019010cW0.hashCode())) * 31;
        C1478905js c1478905js = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1478905js == null ? 0 : c1478905js.hashCode())) * 31;
        C504560Jjn c504560Jjn = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c504560Jjn == null ? 0 : c504560Jjn.hashCode())) * 31;
        C1AAE c1aae = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1aae == null ? 0 : c1aae.hashCode())) * 31;
        C2039707s8 c2039707s8 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2039707s8 == null ? 0 : c2039707s8.hashCode())) * 31;
        C678480Qcd c678480Qcd = this.LJI;
        int iHashCode7 = (iHashCode6 + (c678480Qcd == null ? 0 : c678480Qcd.hashCode())) * 31;
        C550980LcT c550980LcT = this.LJII;
        int iHashCode8 = (iHashCode7 + (c550980LcT == null ? 0 : c550980LcT.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1018870cVm c1018870cVm = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c1018870cVm == null ? 0 : c1018870cVm.hashCode())) * 31;
        C037V c037v = this.LJIIJ;
        return iHashCode10 + (c037v != null ? c037v.hashCode() : 0);
    }

    public final String toString() {
        return "ShoppingGuideState(bgImg=" + this.LIZ + ", brand=" + this.LIZIZ + ", sendIcon=" + this.LIZJ + ", sendMsgUIData=" + this.LIZLLL + ", bottomQuickUIData=" + this.LJ + ", systemWait=" + this.LJFF + ", inputUIData=" + this.LJI + ", toolBar=" + this.LJII + ", parseIcon=" + this.LJIIIIZZ + ", cartEntry=" + this.LJIIIZ + ", uiExtraParams=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C2325231FtG(int i) {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C2325231FtG(String str, C1019010cW0 c1019010cW0, C1478905js c1478905js, C504560Jjn c504560Jjn, C1AAE c1aae, C2039707s8 c2039707s8, C678480Qcd c678480Qcd, C550980LcT c550980LcT, String str2, C1018870cVm c1018870cVm, C037V c037v) {
        this.LIZ = str;
        this.LIZIZ = c1019010cW0;
        this.LIZJ = c1478905js;
        this.LIZLLL = c504560Jjn;
        this.LJ = c1aae;
        this.LJFF = c2039707s8;
        this.LJI = c678480Qcd;
        this.LJII = c550980LcT;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = c1018870cVm;
        this.LJIIJ = c037v;
    }

    public static C2325231FtG LIZ(C2325231FtG c2325231FtG, String str, C1019010cW0 c1019010cW0, C1478905js c1478905js, C504560Jjn c504560Jjn, C1AAE c1aae, C2039707s8 c2039707s8, C678480Qcd c678480Qcd, C550980LcT c550980LcT, String str2, C1018870cVm c1018870cVm, C037V c037v, int i) {
        C037V c037v2 = c037v;
        C1018870cVm c1018870cVm2 = c1018870cVm;
        String str3 = str2;
        C550980LcT c550980LcT2 = c550980LcT;
        C678480Qcd c678480Qcd2 = c678480Qcd;
        C2039707s8 c2039707s82 = c2039707s8;
        C1AAE c1aae2 = c1aae;
        C504560Jjn c504560Jjn2 = c504560Jjn;
        C1478905js c1478905js2 = c1478905js;
        C1019010cW0 c1019010cW02 = c1019010cW0;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c2325231FtG.LIZ;
        }
        if ((i & 2) != 0) {
            c1019010cW02 = c2325231FtG.LIZIZ;
        }
        if ((i & 4) != 0) {
            c1478905js2 = c2325231FtG.LIZJ;
        }
        if ((i & 8) != 0) {
            c504560Jjn2 = c2325231FtG.LIZLLL;
        }
        if ((i & 16) != 0) {
            c1aae2 = c2325231FtG.LJ;
        }
        if ((i & 32) != 0) {
            c2039707s82 = c2325231FtG.LJFF;
        }
        if ((i & 64) != 0) {
            c678480Qcd2 = c2325231FtG.LJI;
        }
        if ((i & 128) != 0) {
            c550980LcT2 = c2325231FtG.LJII;
        }
        if ((i & 256) != 0) {
            str3 = c2325231FtG.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            c1018870cVm2 = c2325231FtG.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            c037v2 = c2325231FtG.LJIIJ;
        }
        c2325231FtG.getClass();
        return new C2325231FtG(str4, c1019010cW02, c1478905js2, c504560Jjn2, c1aae2, c2039707s82, c678480Qcd2, c550980LcT2, str3, c1018870cVm2, c037v2);
    }
}
