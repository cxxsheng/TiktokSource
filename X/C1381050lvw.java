package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381050lvw {
    public final boolean LIZ;
    public final InterfaceC741680SwN LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final UIEvent<Boolean> LJIILJJIL;
    public final float LJIILL;
    public final boolean LJIILLIIL;
    public final JediUnitEvent LJIIZILJ;
    public final JediUnitEvent LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381050lvw)) {
            return false;
        }
        C1381050lvw c1381050lvw = (C1381050lvw) obj;
        return this.LIZ == c1381050lvw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1381050lvw.LIZIZ) && this.LIZJ == c1381050lvw.LIZJ && this.LIZLLL == c1381050lvw.LIZLLL && this.LJ == c1381050lvw.LJ && this.LJFF == c1381050lvw.LJFF && this.LJI == c1381050lvw.LJI && this.LJII == c1381050lvw.LJII && this.LJIIIIZZ == c1381050lvw.LJIIIIZZ && this.LJIIIZ == c1381050lvw.LJIIIZ && this.LJIIJ == c1381050lvw.LJIIJ && this.LJIIJJI == c1381050lvw.LJIIJJI && this.LJIIL == c1381050lvw.LJIIL && this.LJIILIIL == c1381050lvw.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1381050lvw.LJIILJJIL) && Float.compare(this.LJIILL, c1381050lvw.LJIILL) == 0 && this.LJIILLIIL == c1381050lvw.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1381050lvw.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1381050lvw.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        UIEvent<Boolean> uIEvent = this.LJIILJJIL;
        int iHashCode2 = (((((iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31) + Float.floatToIntBits(this.LJIILL)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31;
        JediUnitEvent jediUnitEvent = this.LJIIZILJ;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.LJIJ;
        return iHashCode3 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public final String toString() {
        return "InfiniThumbsStates(rootVisible=" + this.LIZ + ", curPack=" + this.LIZIZ + ", isFold=" + this.LIZJ + ", showGuide=" + this.LIZLLL + ", disableAddBtn=" + this.LJ + ", disableDelete=" + this.LJFF + ", minImageCnt=" + this.LJI + ", canTouch=" + this.LJII + ", isPlaying=" + this.LJIIIIZZ + ", isSlides=" + this.LJIIIZ + ", showDeleteBtn=" + this.LJIIJ + ", enableDragFold=" + this.LJIIJJI + ", autoPlay=" + this.LJIIL + ", isSelectFrameMode=" + this.LJIILIIL + ", toCenterAnim=" + this.LJIILJJIL + ", packProgress=" + this.LJIILL + ", enableFoldAnim=" + this.LJIILLIIL + ", scrollToCurPackWhenCountDownFinish=" + this.LJIIZILJ + ", scrollToLastWithoutSelect=" + this.LJIJ + ')';
    }

    public static C1381050lvw LIZ(C1381050lvw c1381050lvw, InterfaceC741680SwN interfaceC741680SwN, boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, UIEvent uIEvent, float f, boolean z6, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, int i2) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        JediUnitEvent jediUnitEvent3 = jediUnitEvent2;
        boolean z13 = z;
        JediUnitEvent jediUnitEvent4 = jediUnitEvent;
        boolean z14 = z6;
        boolean z15 = z4;
        float f2 = f;
        boolean z16 = z5;
        boolean z17 = z3;
        boolean z18 = z2;
        UIEvent uIEvent2 = uIEvent;
        int i3 = i;
        InterfaceC741680SwN curPack = interfaceC741680SwN;
        boolean z19 = false;
        if ((i2 & 1) != 0) {
            z7 = c1381050lvw.LIZ;
        } else {
            z7 = false;
        }
        if ((i2 & 2) != 0) {
            curPack = c1381050lvw.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z13 = c1381050lvw.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z18 = c1381050lvw.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z17 = c1381050lvw.LJ;
        }
        if ((i2 & 32) != 0) {
            z8 = c1381050lvw.LJFF;
        } else {
            z8 = false;
        }
        if ((i2 & 64) != 0) {
            i3 = c1381050lvw.LJI;
        }
        if ((i2 & 128) != 0) {
            z15 = c1381050lvw.LJII;
        }
        if ((i2 & 256) != 0) {
            z16 = c1381050lvw.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            z9 = c1381050lvw.LJIIIZ;
        } else {
            z9 = false;
        }
        if ((i2 & 1024) != 0) {
            z10 = c1381050lvw.LJIIJ;
        } else {
            z10 = false;
        }
        if ((i2 & 2048) != 0) {
            z11 = c1381050lvw.LJIIJJI;
        } else {
            z11 = false;
        }
        if ((i2 & 4096) != 0) {
            z12 = c1381050lvw.LJIIL;
        } else {
            z12 = false;
        }
        if ((i2 & 8192) != 0) {
            z19 = c1381050lvw.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            uIEvent2 = c1381050lvw.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            f2 = c1381050lvw.LJIILL;
        }
        if ((65536 & i2) != 0) {
            z14 = c1381050lvw.LJIILLIIL;
        }
        if ((131072 & i2) != 0) {
            jediUnitEvent4 = c1381050lvw.LJIIZILJ;
        }
        if ((i2 & 262144) != 0) {
            jediUnitEvent3 = c1381050lvw.LJIJ;
        }
        c1381050lvw.getClass();
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        boolean z20 = z16;
        boolean z21 = z9;
        boolean z22 = z10;
        boolean z23 = z11;
        boolean z24 = z8;
        return new C1381050lvw(z7, curPack, z13, z18, z17, z24, i3, z15, z20, z21, z22, z23, z12, z19, uIEvent2, f2, z14, jediUnitEvent4, jediUnitEvent3);
    }

    public C1381050lvw(boolean z, InterfaceC741680SwN curPack, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, UIEvent<Boolean> uIEvent, float f, boolean z13, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        Intrinsics.checkNotNullParameter(curPack, "curPack");
        this.LIZ = z;
        this.LIZIZ = curPack;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = i;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = z8;
        this.LJIIJ = z9;
        this.LJIIJJI = z10;
        this.LJIIL = z11;
        this.LJIILIIL = z12;
        this.LJIILJJIL = uIEvent;
        this.LJIILL = f;
        this.LJIILLIIL = z13;
        this.LJIIZILJ = jediUnitEvent;
        this.LJIJ = jediUnitEvent2;
    }
}
