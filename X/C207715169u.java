package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.AnchorAlienationButton;
import com.ss.android.ugc.aweme.poi.model.PoiVideoAnchorMargin;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207715169u implements AnonymousClass1688 {
    public static final C207715169u LJIJ;
    public final C16A4 LIZ;
    public final C20774016At LIZIZ;
    public final C16AE LIZJ;
    public final C16A3 LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final UrlModel LJII;
    public final UrlModel LJIIIIZZ;
    public final UrlModel LJIIIZ;
    public final UrlModel LJIIJ;
    public final C1013310cMo LJIIJJI;
    public final PoiVideoAnchorMargin LJIIL;
    public final C16A7 LJIILIIL;
    public final AnchorAlienationButton LJIILJJIL;
    public final int LJIILL;
    public final UrlStruct LJIILLIIL;
    public final UrlStruct LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207715169u)) {
            return false;
        }
        C207715169u c207715169u = (C207715169u) obj;
        return Intrinsics.areEqual(this.LIZ, c207715169u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c207715169u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207715169u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c207715169u.LIZLLL) && this.LJ == c207715169u.LJ && Intrinsics.areEqual(this.LJFF, c207715169u.LJFF) && Intrinsics.areEqual(this.LJI, c207715169u.LJI) && Intrinsics.areEqual(this.LJII, c207715169u.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c207715169u.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c207715169u.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c207715169u.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c207715169u.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c207715169u.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c207715169u.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c207715169u.LJIILJJIL) && this.LJIILL == c207715169u.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c207715169u.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c207715169u.LJIIZILJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LJII;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        UrlModel urlModel4 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (urlModel4 == null ? 0 : urlModel4.hashCode())) * 31;
        C1013310cMo c1013310cMo = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (c1013310cMo == null ? 0 : c1013310cMo.hashCode())) * 31;
        PoiVideoAnchorMargin poiVideoAnchorMargin = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (poiVideoAnchorMargin == null ? 0 : poiVideoAnchorMargin.hashCode())) * 31;
        C16A7 c16a7 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (c16a7 == null ? 0 : c16a7.hashCode())) * 31;
        AnchorAlienationButton anchorAlienationButton = this.LJIILJJIL;
        int iHashCode10 = (((iHashCode9 + (anchorAlienationButton == null ? 0 : anchorAlienationButton.hashCode())) * 31) + this.LJIILL) * 31;
        UrlStruct urlStruct = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        UrlStruct urlStruct2 = this.LJIIZILJ;
        return iHashCode11 + (urlStruct2 != null ? urlStruct2.hashCode() : 0);
    }

    public final String toString() {
        return "PoiViewState(expand=" + this.LIZ + ", pop=" + this.LIZIZ + ", bubble=" + this.LIZJ + ", suffix=" + this.LIZLLL + ", isAvailable=" + this.LJ + ", poiName=" + this.LJFF + ", poiType=" + this.LJI + ", serverIcon=" + this.LJII + ", poiIcon=" + this.LJIIIIZZ + ", poiEntryIcon=" + this.LJIIIZ + ", anchorIcon=" + this.LJIIJ + ", anchorStyle=" + this.LJIIJJI + ", poiVideoAnchorMargin=" + this.LJIIL + ", singleOptInfo=" + this.LJIILIIL + ", buttonOptInfo=" + this.LJIILJJIL + ", largeFontHeight=" + this.LJIILL + ", commentIcon=" + this.LJIILLIIL + ", darkCommentIcon=" + this.LJIIZILJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C16A4 c16a4 = C16A4.LJFF;
        C16A4 c16a4LIZ = C16AH.LIZ();
        C20774016At c20774016At = C20774016At.LJIIIZ;
        C20774016At c20774016AtLIZ = C20774116Au.LIZ();
        C16AE c16aeLIZ = C16AE.LIZ(C16AE.LIZLLL);
        C16A3 c16a3 = C16A3.LJFF;
        LJIJ = new C207715169u(c16a4LIZ, c20774016AtLIZ, c16aeLIZ, C16AG.LIZ(), false, "", null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 262080);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C207715169u(C16A4 c16a4, C20774016At c20774016At, C16AE c16ae, C16A3 c16a3, boolean z, String str, String str2, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, C1013310cMo c1013310cMo, PoiVideoAnchorMargin poiVideoAnchorMargin, C16A7 c16a7, AnchorAlienationButton anchorAlienationButton, int i) {
        int i2;
        AnchorAlienationButton anchorAlienationButton2 = anchorAlienationButton;
        C16A7 c16a72 = c16a7;
        PoiVideoAnchorMargin poiVideoAnchorMargin2 = poiVideoAnchorMargin;
        C1013310cMo c1013310cMo2 = c1013310cMo;
        UrlModel urlModel5 = urlModel4;
        UrlModel urlModel6 = urlModel3;
        UrlModel urlModel7 = urlModel2;
        UrlModel urlModel8 = urlModel;
        String str3 = (i & 64) != 0 ? null : str2;
        urlModel8 = (i & 128) != 0 ? null : urlModel8;
        urlModel7 = (i & 256) != 0 ? null : urlModel7;
        urlModel6 = (i & 512) != 0 ? null : urlModel6;
        urlModel5 = (i & 1024) != 0 ? null : urlModel5;
        c1013310cMo2 = (i & 2048) != 0 ? null : c1013310cMo2;
        poiVideoAnchorMargin2 = (i & 4096) != 0 ? null : poiVideoAnchorMargin2;
        c16a72 = (i & 8192) != 0 ? null : c16a72;
        anchorAlienationButton2 = (i & 16384) != 0 ? null : anchorAlienationButton2;
        if ((i & 32768) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(c16a4, c20774016At, c16ae, c16a3, z, str, str3, urlModel8, urlModel7, urlModel6, urlModel5, c1013310cMo2, poiVideoAnchorMargin2, c16a72, anchorAlienationButton2, i2, null, null);
    }

    public C207715169u(C16A4 expand, C20774016At pop, C16AE bubble, C16A3 suffix, boolean z, String poiName, String str, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, UrlModel urlModel4, C1013310cMo c1013310cMo, PoiVideoAnchorMargin poiVideoAnchorMargin, C16A7 c16a7, AnchorAlienationButton anchorAlienationButton, int i, UrlStruct urlStruct, UrlStruct urlStruct2) {
        Intrinsics.checkNotNullParameter(expand, "expand");
        Intrinsics.checkNotNullParameter(pop, "pop");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(poiName, "poiName");
        this.LIZ = expand;
        this.LIZIZ = pop;
        this.LIZJ = bubble;
        this.LIZLLL = suffix;
        this.LJ = z;
        this.LJFF = poiName;
        this.LJI = str;
        this.LJII = urlModel;
        this.LJIIIIZZ = urlModel2;
        this.LJIIIZ = urlModel3;
        this.LJIIJ = urlModel4;
        this.LJIIJJI = c1013310cMo;
        this.LJIIL = poiVideoAnchorMargin;
        this.LJIILIIL = c16a7;
        this.LJIILJJIL = anchorAlienationButton;
        this.LJIILL = i;
        this.LJIILLIIL = urlStruct;
        this.LJIIZILJ = urlStruct2;
    }
}
