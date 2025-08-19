package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.NewBottomDetailDownloadViewStyle;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19624511jU implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final NewBottomDetailDownloadViewStyle LJII;
    public final C971300bH3 LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final C19619111ic LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19624511jU)) {
            return false;
        }
        C19624511jU c19624511jU = (C19624511jU) obj;
        return Intrinsics.areEqual(this.LIZ, c19624511jU.LIZ) && this.LIZIZ == c19624511jU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19624511jU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19624511jU.LIZLLL) && this.LJ == c19624511jU.LJ && this.LJFF == c19624511jU.LJFF && this.LJI == c19624511jU.LJI && Intrinsics.areEqual(this.LJII, c19624511jU.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19624511jU.LJIIIIZZ) && this.LJIIIZ == c19624511jU.LJIIIZ && this.LJIIJ == c19624511jU.LJIIJ && this.LJIIJJI == c19624511jU.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c19624511jU.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19624511jU.LJIILIIL) && this.LJIILJJIL == c19624511jU.LJIILJJIL && this.LJIILL == c19624511jU.LJIILL && this.LJIILLIIL == c19624511jU.LJIILLIIL;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 43;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int i = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.LJII;
        int iHashCode2 = (i + (newBottomDetailDownloadViewStyle == null ? 0 : newBottomDetailDownloadViewStyle.hashCode())) * 31;
        C971300bH3 c971300bH3 = this.LJIIIIZZ;
        int iHashCode3 = (((((((iHashCode2 + (c971300bH3 == null ? 0 : c971300bH3.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        String str = this.LJIIL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        C19619111ic c19619111ic = this.LJIILIIL;
        return ((((((iHashCode4 + (c19619111ic != null ? c19619111ic.hashCode() : 0)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "NewBetaDownloadProps(ID=" + this.LIZ + ", isQualified=" + this.LIZIZ + ", openScheme=" + this.LIZJ + ", planId=" + this.LIZLLL + ", supportPlatform=" + this.LJ + ", autoDownload=" + this.LJFF + ", autoOpen=" + this.LJI + ", style=" + this.LJII + ", pcStyle=" + this.LJIIIIZZ + ", testPlanOpenType=" + this.LJIIIZ + ", reservedStatus=" + this.LJIIJ + ", testQualificationType=" + this.LJIIJJI + ", activationCode=" + this.LJIIL + ", downloadBtnData=" + this.LJIILIIL + ", showLoading=" + this.LJIILJJIL + ", onBetaQualificationReady=" + this.LJIILL + ", gameStage=" + this.LJIILLIIL + ')';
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

    public static C19624511jU LIZJ(C19624511jU c19624511jU, boolean z, int i, String str, boolean z2, boolean z3, int i2) {
        String ID;
        String openScheme;
        String planId;
        long j;
        boolean z4;
        boolean z5;
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle;
        C971300bH3 c971300bH3;
        int i3;
        int i4;
        int i5;
        boolean z6 = z3;
        boolean z7 = z;
        String str2 = str;
        boolean z8 = z2;
        int i6 = i;
        C19619111ic c19619111ic = null;
        if ((i2 & 1) != 0) {
            ID = c19624511jU.LIZ;
        } else {
            ID = null;
        }
        if ((i2 & 2) != 0) {
            z7 = c19624511jU.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            openScheme = c19624511jU.LIZJ;
        } else {
            openScheme = null;
        }
        if ((i2 & 8) != 0) {
            planId = c19624511jU.LIZLLL;
        } else {
            planId = null;
        }
        if ((i2 & 16) != 0) {
            j = c19624511jU.LJ;
        } else {
            j = 0;
        }
        if ((i2 & 32) != 0) {
            z4 = c19624511jU.LJFF;
        } else {
            z4 = false;
        }
        if ((i2 & 64) != 0) {
            z5 = c19624511jU.LJI;
        } else {
            z5 = false;
        }
        if ((i2 & 128) != 0) {
            newBottomDetailDownloadViewStyle = c19624511jU.LJII;
        } else {
            newBottomDetailDownloadViewStyle = null;
        }
        if ((i2 & 256) != 0) {
            c971300bH3 = c19624511jU.LJIIIIZZ;
        } else {
            c971300bH3 = null;
        }
        if ((i2 & 512) != 0) {
            i3 = c19624511jU.LJIIIZ;
        } else {
            i3 = 0;
        }
        if ((i2 & 1024) != 0) {
            i6 = c19624511jU.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            i4 = c19624511jU.LJIIJJI;
        } else {
            i4 = 0;
        }
        if ((i2 & 4096) != 0) {
            str2 = c19624511jU.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            c19619111ic = c19624511jU.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            z8 = c19624511jU.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            z6 = c19624511jU.LJIILL;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            i5 = c19624511jU.LJIILLIIL;
        } else {
            i5 = 0;
        }
        c19624511jU.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(openScheme, "openScheme");
        Intrinsics.checkNotNullParameter(planId, "planId");
        return new C19624511jU(ID, z7, openScheme, planId, j, z4, z5, newBottomDetailDownloadViewStyle, c971300bH3, i3, i6, i4, str2, c19619111ic, z8, z6, i5);
    }

    public C19624511jU(String ID, boolean z, String openScheme, String planId, long j, boolean z2, boolean z3, NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle, C971300bH3 c971300bH3, int i, int i2, int i3, String str, C19619111ic c19619111ic, boolean z4, boolean z5, int i4) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(openScheme, "openScheme");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = openScheme;
        this.LIZLLL = planId;
        this.LJ = j;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = newBottomDetailDownloadViewStyle;
        this.LJIIIIZZ = c971300bH3;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = str;
        this.LJIILIIL = c19619111ic;
        this.LJIILJJIL = z4;
        this.LJIILL = z5;
        this.LJIILLIIL = i4;
    }
}
