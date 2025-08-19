package X;

import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255641DAh {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<User> LIZLLL;
    public final List<User> LJ;
    public final String LJFF;
    public final boolean LJI;
    public final Aweme LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final int LJIILL;
    public final boolean LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final boolean LJIJI;
    public final List<String> LJIJJ;
    public final boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final C1778170wGS LJJIII;

    public C2255641DAh() {
        this(0, 0, 0, null, null, null, false, null, null, null, null, false, false, false, 0, false, null, null, false, null, false, false, false, false, false, false, null, 268435455);
    }

    public C2255641DAh(int i, int i2, int i3, List list, List list2, String str, boolean z, Aweme aweme, boolean z2, int i4, boolean z3, String str2) {
        this(i, i2, i3, list, list2, str, z, aweme, "", "video_post_page", "", false, false, z2, i4, z3, str2, null, false, null, false, false, false, false, false, false, null, 268173312);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255641DAh)) {
            return false;
        }
        C2255641DAh c2255641DAh = (C2255641DAh) obj;
        return this.LIZ == c2255641DAh.LIZ && this.LIZIZ == c2255641DAh.LIZIZ && this.LIZJ == c2255641DAh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2255641DAh.LIZLLL) && Intrinsics.areEqual(this.LJ, c2255641DAh.LJ) && Intrinsics.areEqual(this.LJFF, c2255641DAh.LJFF) && this.LJI == c2255641DAh.LJI && Intrinsics.areEqual(this.LJII, c2255641DAh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2255641DAh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2255641DAh.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2255641DAh.LJIIJ) && this.LJIIJJI == c2255641DAh.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c2255641DAh.LJIIL) && this.LJIILIIL == c2255641DAh.LJIILIIL && this.LJIILJJIL == c2255641DAh.LJIILJJIL && this.LJIILL == c2255641DAh.LJIILL && this.LJIILLIIL == c2255641DAh.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c2255641DAh.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c2255641DAh.LJIJ) && this.LJIJI == c2255641DAh.LJIJI && Intrinsics.areEqual(this.LJIJJ, c2255641DAh.LJIJJ) && this.LJIJJLI == c2255641DAh.LJIJJLI && this.LJIL == c2255641DAh.LJIL && this.LJJ == c2255641DAh.LJJ && this.LJJI == c2255641DAh.LJJI && this.LJJIFFI == c2255641DAh.LJJIFFI && this.LJJII == c2255641DAh.LJJII && Intrinsics.areEqual(this.LJJIII, c2255641DAh.LJJIII);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<User> list = this.LIZLLL;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<User> list2 = this.LJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Aweme aweme = this.LJII;
        int iHashCode4 = (iHashCode3 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        String str3 = this.LJIIJ;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3 = this.LJIIL;
        int iHashCode7 = (((((((((iHashCode6 + (function3 == null ? 0 : function3.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + this.LJIILL) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31;
        String str4 = this.LJIIZILJ;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIJ;
        int iHashCode9 = (((iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        List<String> list3 = this.LJIJJ;
        int iHashCode10 = (((((((((((((iHashCode9 + (list3 == null ? 0 : list3.hashCode())) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31;
        C1778170wGS c1778170wGS = this.LJJIII;
        return iHashCode10 + (c1778170wGS != null ? c1778170wGS.hashCode() : 0);
    }

    public final String toString() {
        return "PublishPermissionDialogParam(enterFrom=" + this.LIZ + ", permission=" + this.LIZIZ + ", allowRecommend=" + this.LIZJ + ", excludeUserList=" + this.LIZLLL + ", partSeeUserList=" + this.LJ + ", awemeId=" + this.LJFF + ", canSetExclude=" + this.LJI + ", aweme=" + this.LJII + ", enterFromString=" + this.LJIIIIZZ + ", pageEnterFrom=" + this.LJIIIZ + ", creationId=" + this.LJIIJ + ", canShowTTLItem=" + this.LJIIJJI + ", initAdvancedSettingsAction=" + this.LJIIL + ", hidePrivateItem=" + this.LJIILIIL + ", isPaidToWatch=" + this.LJIILJJIL + ", xgPermission=" + this.LJIILL + ", canShowXGPermissionSettings=" + this.LJIILLIIL + ", pitayaAwemeId=" + this.LJIIZILJ + ", shootWay=" + this.LJIJ + ", isFromNotes=" + this.LJIJI + ", dontShareUidList=" + this.LJIJJ + ", showTopBarExperiment=" + this.LJIJJLI + ", hasScheduledPublish=" + this.LJIL + ", fromSocialCamera=" + this.LJJ + ", showNewMatePanelAtPublish=" + this.LJJI + ", showPanelPermissionTitle=" + this.LJJIFFI + ", banDismissAfterClick=" + this.LJJII + ", momentCameraDialogData=" + this.LJJIII + ')';
    }

    public C2255641DAh(int i, int i2, int i3, List list, List list2, String str, boolean z, Aweme aweme, String str2, String str3, String str4, boolean z2, boolean z3, boolean z4, int i4, boolean z5, String str5, String str6, boolean z6, List list3, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, C1778170wGS c1778170wGS, int i5) {
        boolean z13 = z4;
        boolean z14 = z3;
        boolean z15 = z2;
        String str7 = str4;
        String pageEnterFrom = str3;
        String str8 = str2;
        Aweme aweme2 = aweme;
        boolean z16 = z;
        String str9 = str;
        List list4 = list2;
        List list5 = list;
        int i6 = i3;
        int i7 = i2;
        C1778170wGS c1778170wGS2 = c1778170wGS;
        boolean z17 = z12;
        boolean z18 = z11;
        boolean z19 = z10;
        boolean z20 = z9;
        boolean z21 = z8;
        boolean z22 = z7;
        List list6 = list3;
        boolean z23 = z6;
        String str10 = str6;
        String str11 = str5;
        boolean z24 = z5;
        int i8 = i4;
        int i9 = (i5 & 1) != 0 ? 0 : i;
        i7 = (i5 & 2) != 0 ? 0 : i7;
        i6 = (i5 & 4) != 0 ? 0 : i6;
        list5 = (i5 & 8) != 0 ? null : list5;
        list4 = (i5 & 16) != 0 ? null : list4;
        str9 = (i5 & 32) != 0 ? null : str9;
        z16 = (i5 & 64) != 0 ? true : z16;
        aweme2 = (i5 & 128) != 0 ? null : aweme2;
        str8 = (i5 & 256) != 0 ? null : str8;
        pageEnterFrom = (i5 & 512) != 0 ? "video_post_page" : pageEnterFrom;
        str7 = (i5 & 1024) != 0 ? null : str7;
        z15 = (i5 & 2048) != 0 ? false : z15;
        z14 = (i5 & 8192) != 0 ? false : z14;
        z13 = (i5 & 16384) != 0 ? false : z13;
        i8 = (32768 & i5) != 0 ? 0 : i8;
        z24 = (65536 & i5) != 0 ? false : z24;
        str11 = (131072 & i5) != 0 ? null : str11;
        str10 = (262144 & i5) != 0 ? null : str10;
        z23 = (524288 & i5) != 0 ? false : z23;
        list6 = (1048576 & i5) != 0 ? null : list6;
        z22 = (2097152 & i5) != 0 ? false : z22;
        z21 = (4194304 & i5) != 0 ? false : z21;
        z20 = (8388608 & i5) != 0 ? false : z20;
        z19 = (16777216 & i5) != 0 ? false : z19;
        z18 = (33554432 & i5) != 0 ? false : z18;
        z17 = (67108864 & i5) != 0 ? false : z17;
        c1778170wGS2 = (i5 & 134217728) != 0 ? null : c1778170wGS2;
        Intrinsics.checkNotNullParameter(pageEnterFrom, "pageEnterFrom");
        this.LIZ = i9;
        this.LIZIZ = i7;
        this.LIZJ = i6;
        this.LIZLLL = list5;
        this.LJ = list4;
        this.LJFF = str9;
        this.LJI = z16;
        this.LJII = aweme2;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = pageEnterFrom;
        this.LJIIJ = str7;
        this.LJIIJJI = z15;
        this.LJIIL = null;
        this.LJIILIIL = z14;
        this.LJIILJJIL = z13;
        this.LJIILL = i8;
        this.LJIILLIIL = z24;
        this.LJIIZILJ = str11;
        this.LJIJ = str10;
        this.LJIJI = z23;
        this.LJIJJ = list6;
        this.LJIJJLI = z22;
        this.LJIL = z21;
        this.LJJ = z20;
        this.LJJI = z19;
        this.LJJIFFI = z18;
        this.LJJII = z17;
        this.LJJIII = c1778170wGS2;
    }
}
