package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZQF, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQF {
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public C0ZPO LIZ = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
    public C0ZPO LIZIZ = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
    public String LJFF = "";
    public C0ZPO LJI = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
    public C0ZPO LJIIJ = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i;
        int i2;
        int iHashCode3;
        C0ZPO c0zpo = this.LIZ;
        int iHashCode4 = 0;
        if (c0zpo != null) {
            iHashCode = c0zpo.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = iHashCode * 31;
        C0ZPO c0zpo2 = this.LIZIZ;
        if (c0zpo2 != null) {
            iHashCode2 = c0zpo2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        int i5 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i6 = (i4 + i) * 31;
        if (this.LIZLLL) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int iHashCode5 = (((((i6 + i2) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31;
        C0ZPO c0zpo3 = this.LJI;
        if (c0zpo3 != null) {
            iHashCode3 = c0zpo3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i7 = (((iHashCode5 + iHashCode3) * 31) + this.LJII) * 31;
        if (!this.LJIIIIZZ) {
            i5 = 1237;
        }
        int i8 = (((i7 + i5) * 31) + this.LJIIIZ) * 31;
        C0ZPO c0zpo4 = this.LJIIJ;
        if (c0zpo4 != null) {
            iHashCode4 = c0zpo4.hashCode();
        }
        return i8 + iHashCode4;
    }

    public final String toString() {
        return "PlayerExtraRenderSeiInfo(gameAreaInfo=" + this.LIZ + ", cameraAreaInfo=" + this.LIZIZ + ", cameraHidden=" + this.LIZJ + ", gameHidden=" + this.LIZLLL + ", displayMode=" + this.LJ + ", gameRoomId='" + this.LJFF + "', cameraCustomAreaInfo=" + this.LJI + ", cameraVerticalType=" + this.LJII + ", cameraHorizontalHidden=" + this.LJIIIIZZ + ", cameraHorizontalType=" + this.LJIIIZ + ", cameraHorizontalPosition=" + this.LJIIJ + ')';
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0ZQF.class, cls) || !(obj instanceof C0ZQF)) {
            return false;
        }
        C0ZQF c0zqf = (C0ZQF) obj;
        if (Intrinsics.areEqual(this.LIZ, c0zqf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zqf.LIZIZ) && this.LIZJ == c0zqf.LIZJ && this.LIZLLL == c0zqf.LIZLLL && this.LJ == c0zqf.LJ && Intrinsics.areEqual(this.LJFF, c0zqf.LJFF) && Intrinsics.areEqual(this.LJI, c0zqf.LJI) && this.LJII == c0zqf.LJII && this.LJIIIIZZ == c0zqf.LJIIIIZZ && this.LJIIIZ == c0zqf.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0zqf.LJIIJ)) {
            return true;
        }
        return false;
    }
}
