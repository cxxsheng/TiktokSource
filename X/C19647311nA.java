package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19647311nA implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Long LIZLLL;
    public final int LJ;
    public final UniversalBtnConfig LJFF;
    public final UniversalBtnConfig LJI;
    public final UniversalBtnConfig LJII;
    public final UniversalBtnConfig LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19647311nA)) {
            return false;
        }
        C19647311nA c19647311nA = (C19647311nA) obj;
        return Intrinsics.areEqual(this.LIZ, c19647311nA.LIZ) && this.LIZIZ == c19647311nA.LIZIZ && this.LIZJ == c19647311nA.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19647311nA.LIZLLL) && this.LJ == c19647311nA.LJ && Intrinsics.areEqual(this.LJFF, c19647311nA.LJFF) && Intrinsics.areEqual(this.LJI, c19647311nA.LJI) && Intrinsics.areEqual(this.LJII, c19647311nA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19647311nA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19647311nA.LJIIIZ) && this.LJIIJ == c19647311nA.LJIIJ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 48;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.LJ) * 31;
        UniversalBtnConfig universalBtnConfig = this.LJFF;
        int iHashCode3 = (iHashCode2 + (universalBtnConfig == null ? 0 : universalBtnConfig.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig2 = this.LJI;
        int iHashCode4 = (iHashCode3 + (universalBtnConfig2 == null ? 0 : universalBtnConfig2.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig3 = this.LJII;
        int iHashCode5 = (iHashCode4 + (universalBtnConfig3 == null ? 0 : universalBtnConfig3.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig4 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (universalBtnConfig4 == null ? 0 : universalBtnConfig4.hashCode())) * 31;
        String str = this.LJIIIZ;
        return ((iHashCode6 + (str != null ? str.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "NewReserveProps(ID=" + this.LIZ + ", hasDone=" + this.LIZIZ + ", showLoading=" + this.LIZJ + ", supportPlatform=" + this.LIZLLL + ", reserveTheme=" + this.LJ + ", reverseStyle=" + this.LJFF + ", unReverseStyle=" + this.LJI + ", unSupportStyle=" + this.LJII + ", gameOnlineStyle=" + this.LJIIIIZZ + ", autoAction=" + this.LJIIIZ + ", interactiveStyle=" + this.LJIIJ + ')';
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19647311nA(String ID, boolean z, boolean z2, Long l, int i, UniversalBtnConfig universalBtnConfig, UniversalBtnConfig universalBtnConfig2, UniversalBtnConfig universalBtnConfig3, UniversalBtnConfig universalBtnConfig4, String str, int i2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = l;
        this.LJ = i;
        this.LJFF = universalBtnConfig;
        this.LJI = universalBtnConfig2;
        this.LJII = universalBtnConfig3;
        this.LJIIIIZZ = universalBtnConfig4;
        this.LJIIIZ = str;
        this.LJIIJ = i2;
    }
}
