package X;

import android.app.Activity;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bs1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994220bs1 {
    public final Activity LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public final C994360bsF LIZLLL;
    public final String LJ;
    public final NearbyBottomDialogStruct LJFF;
    public final Integer LJI;
    public final NearbyDiamondVM LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final InterfaceC1016070cRG LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994220bs1)) {
            return false;
        }
        C994220bs1 c994220bs1 = (C994220bs1) obj;
        return Intrinsics.areEqual(this.LIZ, c994220bs1.LIZ) && this.LIZIZ == c994220bs1.LIZIZ && this.LIZJ == c994220bs1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c994220bs1.LIZLLL) && Intrinsics.areEqual(this.LJ, c994220bs1.LJ) && Intrinsics.areEqual(this.LJFF, c994220bs1.LJFF) && Intrinsics.areEqual(this.LJI, c994220bs1.LJI) && Intrinsics.areEqual(this.LJII, c994220bs1.LJII) && this.LJIIIIZZ == c994220bs1.LJIIIIZZ && this.LJIIIZ == c994220bs1.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c994220bs1.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C994360bsF c994360bsF = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c994360bsF == null ? 0 : c994360bsF.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = this.LJFF;
        int iHashCode4 = (iHashCode3 + (nearbyBottomDialogStruct == null ? 0 : nearbyBottomDialogStruct.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        NearbyDiamondVM nearbyDiamondVM = this.LJII;
        int iHashCode6 = (((((iHashCode5 + (nearbyDiamondVM == null ? 0 : nearbyDiamondVM.hashCode())) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        InterfaceC1016070cRG interfaceC1016070cRG = this.LJIIJ;
        return iHashCode6 + (interfaceC1016070cRG != null ? interfaceC1016070cRG.hashCode() : 0);
    }

    public final String toString() {
        return "OpenDialogBuilder(activity=" + this.LIZ + ", skyLightShow=" + this.LIZIZ + ", triggerSource=" + this.LIZJ + ", params=" + this.LIZLLL + ", diamondData=" + this.LJ + ", guideContext=" + this.LJFF + ", scene=" + this.LJI + ", skylightViewModel=" + this.LJII + ", backBgRes=" + this.LJIIIIZZ + ", isFull=" + this.LJIIIZ + ", callBack=" + this.LJIIJ + ')';
    }

    public C994220bs1(Activity activity, boolean z, int i, C994360bsF c994360bsF, String str, NearbyBottomDialogStruct nearbyBottomDialogStruct, Integer num, NearbyDiamondVM nearbyDiamondVM, int i2, boolean z2, InterfaceC1016070cRG interfaceC1016070cRG) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = c994360bsF;
        this.LJ = str;
        this.LJFF = nearbyBottomDialogStruct;
        this.LJI = num;
        this.LJII = nearbyDiamondVM;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = z2;
        this.LJIIJ = interfaceC1016070cRG;
    }
}
