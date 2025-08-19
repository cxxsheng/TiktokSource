package X;

import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SGI, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SGI {
    public final InterfaceC716890RxU LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final Boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> LJIIL;
    public final boolean LJIILIIL;

    public C0SGI() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SGI)) {
            return false;
        }
        C0SGI c0sgi = (C0SGI) obj;
        return Intrinsics.areEqual(this.LIZ, c0sgi.LIZ) && this.LIZIZ == c0sgi.LIZIZ && this.LIZJ == c0sgi.LIZJ && this.LIZLLL == c0sgi.LIZLLL && this.LJ == c0sgi.LJ && this.LJFF == c0sgi.LJFF && this.LJI == c0sgi.LJI && Intrinsics.areEqual(this.LJII, c0sgi.LJII) && this.LJIIIIZZ == c0sgi.LJIIIIZZ && this.LJIIIZ == c0sgi.LJIIIZ && this.LJIIJ == c0sgi.LJIIJ && this.LJIIJJI == c0sgi.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c0sgi.LJIIL) && this.LJIILIIL == c0sgi.LJIILIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Boolean bool = this.LJII;
        int iHashCode2 = (((((((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI) * 31;
        MutableLiveData<Triple<Integer, Integer, Intent>> mutableLiveData = this.LJIIL;
        return ((iHashCode2 + (mutableLiveData != null ? mutableLiveData.hashCode() : 0)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "MusicSelectionConfig(musicController=" + this.LIZ + ", enableVolumeAdjustment=" + this.LIZIZ + ", enableCutMusic=" + this.LIZJ + ", enableLyricSticker=" + this.LIZLLL + ", enableSearchMusic=" + this.LJ + ", enableCollectTab=" + this.LJFF + ", enableRecentTab=" + this.LJI + ", enableBottomCheckbox=" + this.LJII + ", forceUseHorizontalPanel=" + this.LJIIIIZZ + ", supportDeleteMusic=" + this.LJIIIZ + ", autoUseFirstMusic=" + this.LJIIJ + ", musicPanelSource=" + this.LJIIJJI + ", onActivityResult=" + this.LJIIL + ", needHideImport=" + this.LJIILIIL + ')';
    }

    public C0SGI(InterfaceC716890RxU musicController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Boolean bool, boolean z6, int i, boolean z7, int i2) {
        boolean z8;
        boolean z9 = z2;
        boolean z10 = z3;
        boolean z11 = z4;
        boolean z12 = z5;
        Boolean bool2 = bool;
        boolean z13 = z6;
        int i3 = i;
        boolean z14 = z7;
        boolean z15 = (i2 & 2) != 0 ? true : z;
        z9 = (i2 & 4) != 0 ? true : z9;
        z10 = (i2 & 8) != 0 ? true : z10;
        z11 = (i2 & 16) != 0 ? true : z11;
        z12 = (i2 & 32) != 0 ? true : z12;
        if ((i2 & 64) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        bool2 = (i2 & 128) != 0 ? null : bool2;
        z13 = (i2 & 512) != 0 ? true : z13;
        boolean z16 = (i2 & 1024) != 0;
        i3 = (i2 & 2048) != 0 ? 0 : i3;
        z14 = (i2 & 8192) != 0 ? false : z14;
        Intrinsics.checkNotNullParameter(musicController, "musicController");
        this.LIZ = musicController;
        this.LIZIZ = z15;
        this.LIZJ = z9;
        this.LIZLLL = z10;
        this.LJ = z11;
        this.LJFF = z12;
        this.LJI = z8;
        this.LJII = bool2;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z13;
        this.LJIIJ = z16;
        this.LJIIJJI = i3;
        this.LJIIL = null;
        this.LJIILIIL = z14;
    }
}
