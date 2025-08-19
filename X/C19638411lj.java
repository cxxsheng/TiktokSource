package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19638411lj implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final IUniversalBtnConfig LJII;
    public final IUniversalBtnConfig LJIIIIZZ;
    public final IUniversalBtnConfig LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final int LJIILL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19638411lj)) {
            return false;
        }
        C19638411lj c19638411lj = (C19638411lj) obj;
        return Intrinsics.areEqual(this.LIZ, c19638411lj.LIZ) && this.LIZIZ == c19638411lj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19638411lj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19638411lj.LIZLLL) && this.LJ == c19638411lj.LJ && this.LJFF == c19638411lj.LJFF && this.LJI == c19638411lj.LJI && Intrinsics.areEqual(this.LJII, c19638411lj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19638411lj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19638411lj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19638411lj.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19638411lj.LJIIJJI) && this.LJIIL == c19638411lj.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c19638411lj.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19638411lj.LJIILJJIL) && this.LJIILL == c19638411lj.LJIILL;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 50;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int iHashCode2 = (((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJIIL) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJIILL;
    }

    public final String toString() {
        return "NewBetaSignUpProps(ID=" + this.LIZ + ", isApplied=" + this.LIZIZ + ", applyUrl=" + this.LIZJ + ", planId=" + this.LIZLLL + ", supportPlatform=" + this.LJ + ", isSupportAndroid=" + this.LJFF + ", isLoading=" + this.LJI + ", applyStyle=" + this.LJII + ", notApplyStyle=" + this.LJIIIIZZ + ", unSupportStyle=" + this.LJIIIZ + ", successToastForNative=" + this.LJIIJ + ", signResultForLynx=" + this.LJIIJJI + ", reservedStatus=" + this.LJIIL + ", applySuccessSchema=" + this.LJIILIIL + ", autoAction=" + this.LJIILJJIL + ", gameStage=" + this.LJIILL + ')';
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

    public C19638411lj(String ID, boolean z, String applyUrl, String planId, long j, boolean z2, boolean z3, IUniversalBtnConfig applyStyle, IUniversalBtnConfig notApplyStyle, IUniversalBtnConfig unSupportStyle, String str, String str2, int i, String str3, String str4, int i2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(applyUrl, "applyUrl");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(applyStyle, "applyStyle");
        Intrinsics.checkNotNullParameter(notApplyStyle, "notApplyStyle");
        Intrinsics.checkNotNullParameter(unSupportStyle, "unSupportStyle");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = applyUrl;
        this.LIZLLL = planId;
        this.LJ = j;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = applyStyle;
        this.LJIIIIZZ = notApplyStyle;
        this.LJIIIZ = unSupportStyle;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIL = i;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
        this.LJIILL = i2;
    }
}
