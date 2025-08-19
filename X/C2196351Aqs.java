package X;

import com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196351Aqs {
    public String LIZ;
    public final C1348590l5a LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C2196411Aqy LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final MainTitleTagStyle LJIIIZ;
    public final C1345790l14 LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196351Aqs)) {
            return false;
        }
        C2196351Aqs c2196351Aqs = (C2196351Aqs) obj;
        return Intrinsics.areEqual(this.LIZ, c2196351Aqs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196351Aqs.LIZIZ) && this.LIZJ == c2196351Aqs.LIZJ && this.LIZLLL == c2196351Aqs.LIZLLL && this.LJ == c2196351Aqs.LJ && this.LJFF == c2196351Aqs.LJFF && Intrinsics.areEqual(this.LJI, c2196351Aqs.LJI) && this.LJII == c2196351Aqs.LJII && this.LJIIIIZZ == c2196351Aqs.LJIIIIZZ && this.LJIIIZ == c2196351Aqs.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2196351Aqs.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1348590l5a c1348590l5a = this.LIZIZ;
        int iHashCode2 = (((((((((((((((((iHashCode + (c1348590l5a == null ? 0 : c1348590l5a.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ.hashCode()) * 31;
        C1345790l14 c1345790l14 = this.LJIIJ;
        return iHashCode2 + (c1345790l14 != null ? c1345790l14.hashCode() : 0);
    }

    public final String toString() {
        return "DiversionDialogUIResourceData(coverUrl=" + this.LIZ + ", lunaColorKV=" + this.LIZIZ + ", canScrollHide=" + this.LIZJ + ", showSocialRelation=" + this.LIZLLL + ", showProductComment=" + this.LJ + ", showMiniCover=" + this.LJFF + ", buttonBrightConfig=" + this.LJI + ", touchHotspotSwitchOpen=" + this.LJII + ", showBackgroundColor=" + this.LJIIIIZZ + ", mainTitleTagStyle=" + this.LJIIIZ + ", playlistConfig=" + this.LJIIJ + ')';
    }

    public C2196351Aqs(String str, C1348590l5a c1348590l5a, boolean z, MainTitleTagStyle mainTitleTagStyle, C1345790l14 c1345790l14, int i) {
        C2196411Aqy buttonBrightConfig;
        z = (i & 4) != 0 ? false : z;
        if ((i & 64) != 0) {
            buttonBrightConfig = new C2196411Aqy(0);
        } else {
            buttonBrightConfig = null;
        }
        mainTitleTagStyle = (i & 512) != 0 ? MainTitleTagStyle.DEFAULT : mainTitleTagStyle;
        c1345790l14 = (i & 1024) != 0 ? null : c1345790l14;
        Intrinsics.checkNotNullParameter(buttonBrightConfig, "buttonBrightConfig");
        Intrinsics.checkNotNullParameter(mainTitleTagStyle, "mainTitleTagStyle");
        this.LIZ = str;
        this.LIZIZ = c1348590l5a;
        this.LIZJ = z;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = buttonBrightConfig;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = mainTitleTagStyle;
        this.LJIIJ = c1345790l14;
    }
}
