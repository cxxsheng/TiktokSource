package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20787716Ga {
    public final String LIZ;
    public final PoiBundle LIZIZ;
    public final PoiDetail LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final HashMap<String, String> LJ;
    public final PoiExtension LJFF;
    public final int LJI;
    public final boolean LJII;
    public final C1015900cQz LJIIIIZZ;
    public final EventType LJIIIZ;
    public final boolean LJIIJ;
    public final HashMap<String, String> LJIIJJI;
    public final int LJIIL;
    public boolean LJIILIIL;
    public final int LJIILJJIL;
    public final AlbumPageInfo LJIILL;
    public final String LJIILLIIL;
    public final AlbumPageModel LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final PoiCoinLabel LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final boolean LJJII;
    public final boolean LJJIII;
    public final String LJJIIJ;
    public final List<AlbumTabListModel> LJJIIJZLJL;
    public final boolean LJJIIZ;
    public final boolean LJJIIZI;
    public final boolean LJJIJ;

    public C20787716Ga() {
        this(null, null, null, null, null, 0, false, null, null, false, null, 0, false, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, null, null, false, false, false, -1, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20787716Ga)) {
            return false;
        }
        C20787716Ga c20787716Ga = (C20787716Ga) obj;
        return Intrinsics.areEqual(this.LIZ, c20787716Ga.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20787716Ga.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20787716Ga.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20787716Ga.LIZLLL) && Intrinsics.areEqual(this.LJ, c20787716Ga.LJ) && Intrinsics.areEqual(this.LJFF, c20787716Ga.LJFF) && this.LJI == c20787716Ga.LJI && this.LJII == c20787716Ga.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20787716Ga.LJIIIIZZ) && this.LJIIIZ == c20787716Ga.LJIIIZ && this.LJIIJ == c20787716Ga.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c20787716Ga.LJIIJJI) && this.LJIIL == c20787716Ga.LJIIL && this.LJIILIIL == c20787716Ga.LJIILIIL && this.LJIILJJIL == c20787716Ga.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c20787716Ga.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20787716Ga.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20787716Ga.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c20787716Ga.LJIJ) && Intrinsics.areEqual(this.LJIJI, c20787716Ga.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c20787716Ga.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c20787716Ga.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c20787716Ga.LJIL) && Intrinsics.areEqual(this.LJJ, c20787716Ga.LJJ) && this.LJJI == c20787716Ga.LJJI && this.LJJIFFI == c20787716Ga.LJJIFFI && this.LJJII == c20787716Ga.LJJII && this.LJJIII == c20787716Ga.LJJIII && Intrinsics.areEqual(this.LJJIIJ, c20787716Ga.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c20787716Ga.LJJIIJZLJL) && this.LJJIIZ == c20787716Ga.LJJIIZ && this.LJJIIZI == c20787716Ga.LJJIIZI && this.LJJIJ == c20787716Ga.LJJIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        PoiBundle poiBundle = this.LIZIZ;
        int iHashCode2 = (iHashCode + (poiBundle == null ? 0 : poiBundle.hashCode())) * 31;
        PoiDetail poiDetail = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (poiDetail == null ? 0 : poiDetail.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        PoiExtension poiExtension = this.LJFF;
        int iHashCode4 = (((((iHashCode3 + (poiExtension == null ? 0 : poiExtension.hashCode())) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        C1015900cQz c1015900cQz = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (c1015900cQz == null ? 0 : c1015900cQz.hashCode())) * 31;
        EventType eventType = this.LJIIIZ;
        int iHashCode6 = (((((((((((iHashCode5 + (eventType == null ? 0 : eventType.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL) * 31;
        AlbumPageInfo albumPageInfo = this.LJIILL;
        int iHashCode7 = (iHashCode6 + (albumPageInfo == null ? 0 : albumPageInfo.hashCode())) * 31;
        String str2 = this.LJIILLIIL;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AlbumPageModel albumPageModel = this.LJIIZILJ;
        int iHashCode9 = (iHashCode8 + (albumPageModel == null ? 0 : albumPageModel.hashCode())) * 31;
        String str3 = this.LJIJ;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIJI;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIJJ;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        PoiCoinLabel poiCoinLabel = this.LJIJJLI;
        int iHashCode13 = (iHashCode12 + (poiCoinLabel == null ? 0 : poiCoinLabel.hashCode())) * 31;
        String str6 = this.LJIL;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJJ;
        int iHashCode15 = (((((((((((iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + this.LJJIIJ.hashCode()) * 31;
        List<AlbumTabListModel> list = this.LJJIIJZLJL;
        return ((((((iHashCode15 + (list != null ? list.hashCode() : 0)) * 31) + (this.LJJIIZ ? 1231 : 1237)) * 31) + (this.LJJIIZI ? 1231 : 1237)) * 31) + (this.LJJIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "PoiCoverData(traceSessionId=" + this.LIZ + ", poiBundle=" + this.LIZIZ + ", poiDetail=" + this.LIZJ + ", extraUrlParams=" + this.LIZLLL + ", extraDataMap=" + this.LJ + ", poiExtension=" + this.LJFF + ", position=" + this.LJI + ", poiVideoPlaying=" + this.LJII + ", builder=" + this.LJIIIIZZ + ", eventType=" + this.LJIIIZ + ", needAnchor=" + this.LJIIJ + ", trackParams=" + this.LJIIJJI + ", jumpMode=" + this.LJIIL + ", showUploadButton=" + this.LJIILIIL + ", picSum=" + this.LJIILJJIL + ", albumPageInfo=" + this.LJIILL + ", tabId=" + this.LJIILLIIL + ", albumModel=" + this.LJIIZILJ + ", photosReportUrl=" + this.LJIJ + ", galleryBottomLynx=" + this.LJIJI + ", galleryHeaderLynx=" + this.LJIJJ + ", poiCoinLabel=" + this.LJIJJLI + ", albumBottomBarParamsString=" + this.LJIL + ", anchorTabId=" + this.LJJ + ", showShareIcon=" + this.LJJI + ", showTagLabel=" + this.LJJIFFI + ", showMoreIconOnly=" + this.LJJII + ", showMultiPager=" + this.LJJIII + ", anchorPagerType=" + this.LJJIIJ + ", photoPageTabList=" + this.LJJIIJZLJL + ", showSingleLineFilterOnly=" + this.LJJIIZ + ", isHomePoiStyle=" + this.LJJIIZI + ", isAlbumNewStyle=" + this.LJJIJ + ')';
    }

    public C20787716Ga(String str, PoiBundle poiBundle, PoiDetail poiDetail, HashMap map, PoiExtension poiExtension, int i, boolean z, C1015900cQz c1015900cQz, EventType eventType, boolean z2, HashMap map2, int i2, boolean z3, int i3, AlbumPageInfo albumPageInfo, String str2, AlbumPageModel albumPageModel, String str3, String str4, String str5, PoiCoinLabel poiCoinLabel, String str6, String str7, boolean z4, boolean z5, boolean z6, boolean z7, String str8, List list, boolean z8, boolean z9, boolean z10, int i4, int i5) {
        HashMap<String, String> extraUrlParams;
        boolean z11 = z3;
        int i6 = i2;
        HashMap trackParams = map2;
        boolean z12 = z2;
        EventType eventType2 = eventType;
        C1015900cQz c1015900cQz2 = c1015900cQz;
        boolean z13 = z;
        int i7 = i;
        PoiExtension poiExtension2 = poiExtension;
        HashMap extraDataMap = map;
        PoiDetail poiDetail2 = poiDetail;
        PoiBundle poiBundle2 = poiBundle;
        boolean z14 = z10;
        boolean z15 = z8;
        List list2 = list;
        boolean z16 = z9;
        boolean z17 = z7;
        boolean z18 = z6;
        boolean z19 = z5;
        boolean z20 = z4;
        String str9 = str7;
        String str10 = str6;
        String str11 = str5;
        int i8 = i3;
        String str12 = str4;
        String str13 = str3;
        AlbumPageModel albumPageModel2 = albumPageModel;
        String str14 = str2;
        String anchorPagerType = str8;
        AlbumPageInfo albumPageInfo2 = albumPageInfo;
        PoiCoinLabel poiCoinLabel2 = poiCoinLabel;
        String str15 = (i4 & 1) != 0 ? null : str;
        poiBundle2 = (i4 & 2) != 0 ? null : poiBundle2;
        poiDetail2 = (i4 & 4) != 0 ? null : poiDetail2;
        if ((i4 & 8) != 0) {
            extraUrlParams = new HashMap<>();
        } else {
            extraUrlParams = null;
        }
        extraDataMap = (i4 & 16) != 0 ? new HashMap() : extraDataMap;
        poiExtension2 = (i4 & 32) != 0 ? null : poiExtension2;
        i7 = (i4 & 64) != 0 ? 0 : i7;
        z13 = (i4 & 128) != 0 ? false : z13;
        c1015900cQz2 = (i4 & 256) != 0 ? null : c1015900cQz2;
        eventType2 = (i4 & 512) != 0 ? null : eventType2;
        z12 = (i4 & 1024) != 0 ? false : z12;
        trackParams = (i4 & 2048) != 0 ? new HashMap() : trackParams;
        i6 = (i4 & 4096) != 0 ? 0 : i6;
        z11 = (i4 & 8192) != 0 ? false : z11;
        i8 = (i4 & 16384) != 0 ? 0 : i8;
        albumPageInfo2 = (32768 & i4) != 0 ? null : albumPageInfo2;
        str14 = (65536 & i4) != 0 ? null : str14;
        albumPageModel2 = (131072 & i4) != 0 ? null : albumPageModel2;
        str13 = (262144 & i4) != 0 ? null : str13;
        str12 = (524288 & i4) != 0 ? null : str12;
        str11 = (1048576 & i4) != 0 ? null : str11;
        poiCoinLabel2 = (2097152 & i4) != 0 ? null : poiCoinLabel2;
        str10 = (4194304 & i4) != 0 ? null : str10;
        str9 = (8388608 & i4) != 0 ? null : str9;
        z20 = (16777216 & i4) != 0 ? false : z20;
        z19 = (33554432 & i4) != 0 ? false : z19;
        z18 = (67108864 & i4) != 0 ? false : z18;
        z17 = (134217728 & i4) != 0 ? false : z17;
        anchorPagerType = (268435456 & i4) != 0 ? UGCMonitor.TYPE_PHOTO : anchorPagerType;
        list2 = (536870912 & i4) != 0 ? null : list2;
        z15 = (1073741824 & i4) != 0 ? false : z15;
        z16 = (i4 & Integer.MIN_VALUE) != 0 ? false : z16;
        z14 = (i5 & 1) != 0 ? false : z14;
        Intrinsics.checkNotNullParameter(extraUrlParams, "extraUrlParams");
        Intrinsics.checkNotNullParameter(extraDataMap, "extraDataMap");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(anchorPagerType, "anchorPagerType");
        this.LIZ = str15;
        this.LIZIZ = poiBundle2;
        this.LIZJ = poiDetail2;
        this.LIZLLL = extraUrlParams;
        this.LJ = extraDataMap;
        this.LJFF = poiExtension2;
        this.LJI = i7;
        this.LJII = z13;
        this.LJIIIIZZ = c1015900cQz2;
        this.LJIIIZ = eventType2;
        this.LJIIJ = z12;
        this.LJIIJJI = trackParams;
        this.LJIIL = i6;
        this.LJIILIIL = z11;
        this.LJIILJJIL = i8;
        this.LJIILL = albumPageInfo2;
        this.LJIILLIIL = str14;
        this.LJIIZILJ = albumPageModel2;
        this.LJIJ = str13;
        this.LJIJI = str12;
        this.LJIJJ = str11;
        this.LJIJJLI = poiCoinLabel2;
        this.LJIL = str10;
        this.LJJ = str9;
        this.LJJI = z20;
        this.LJJIFFI = z19;
        this.LJJII = z18;
        this.LJJIII = z17;
        this.LJJIIJ = anchorPagerType;
        this.LJJIIJZLJL = list2;
        this.LJJIIZ = z15;
        this.LJJIIZI = z16;
        this.LJJIJ = z14;
    }
}
