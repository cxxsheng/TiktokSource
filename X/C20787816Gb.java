package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiCoinLabel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20787816Gb {
    public final List<C207595165e> LIZ;
    public final int LIZIZ;
    public final AlbumPageInfo LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final PoiBundle LJFF;
    public final C1015900cQz LJI;
    public final EventType LJII;
    public final C790550Ut0 LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public final AlbumPageModel LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final PoiCoinLabel LJIILJJIL;

    public C20787816Gb() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20787816Gb)) {
            return false;
        }
        C20787816Gb c20787816Gb = (C20787816Gb) obj;
        return Intrinsics.areEqual(this.LIZ, c20787816Gb.LIZ) && this.LIZIZ == c20787816Gb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20787816Gb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20787816Gb.LIZLLL) && this.LJ == c20787816Gb.LJ && Intrinsics.areEqual(this.LJFF, c20787816Gb.LJFF) && Intrinsics.areEqual(this.LJI, c20787816Gb.LJI) && this.LJII == c20787816Gb.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c20787816Gb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c20787816Gb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c20787816Gb.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20787816Gb.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20787816Gb.LJIIL) && this.LJIILIIL == c20787816Gb.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c20787816Gb.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        AlbumPageInfo albumPageInfo = this.LIZJ;
        int iHashCode2 = (iHashCode + (albumPageInfo == null ? 0 : albumPageInfo.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31;
        PoiBundle poiBundle = this.LJFF;
        int iHashCode4 = (iHashCode3 + (poiBundle == null ? 0 : poiBundle.hashCode())) * 31;
        C1015900cQz c1015900cQz = this.LJI;
        int iHashCode5 = (iHashCode4 + (c1015900cQz == null ? 0 : c1015900cQz.hashCode())) * 31;
        EventType eventType = this.LJII;
        int iHashCode6 = (((((iHashCode5 + (eventType == null ? 0 : eventType.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        AlbumPageModel albumPageModel = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (albumPageModel == null ? 0 : albumPageModel.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIL;
        int iHashCode9 = (((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJIILIIL) * 31;
        PoiCoinLabel poiCoinLabel = this.LJIILJJIL;
        return iHashCode9 + (poiCoinLabel != null ? poiCoinLabel.hashCode() : 0);
    }

    public final String toString() {
        return "PoiCoverDataForGallery(urlList=" + this.LIZ + ", mode=" + this.LIZIZ + ", albumPageInfo=" + this.LIZJ + ", tabId=" + this.LIZLLL + ", totalNum=" + this.LJ + ", poiBundle=" + this.LJFF + ", builder=" + this.LJI + ", eventType=" + this.LJII + ", perfMonitor=" + this.LJIIIIZZ + ", trackParams=" + this.LJIIIZ + ", albumModel=" + this.LJIIJ + ", galleryHeaderLynx=" + this.LJIIJJI + ", galleryBottomLynx=" + this.LJIIL + ", position=" + this.LJIILIIL + ", poiCoinLabel=" + this.LJIILJJIL + ')';
    }

    public C20787816Gb(List urlList, int i, AlbumPageInfo albumPageInfo, String str, int i2, PoiBundle poiBundle, C1015900cQz c1015900cQz, EventType eventType, C790550Ut0 perfMonitor, HashMap trackParams, AlbumPageModel albumPageModel, String str2, String str3, int i3, PoiCoinLabel poiCoinLabel, int i4) {
        PoiBundle poiBundle2 = poiBundle;
        C1015900cQz c1015900cQz2 = c1015900cQz;
        EventType eventType2 = eventType;
        AlbumPageModel albumPageModel2 = albumPageModel;
        String str4 = str3;
        String str5 = str2;
        int i5 = i3;
        i = (i4 & 2) != 0 ? 0 : i;
        albumPageInfo = (i4 & 4) != 0 ? null : albumPageInfo;
        str = (i4 & 8) != 0 ? "" : str;
        poiBundle2 = (i4 & 32) != 0 ? null : poiBundle2;
        c1015900cQz2 = (i4 & 64) != 0 ? null : c1015900cQz2;
        eventType2 = (i4 & 128) != 0 ? null : eventType2;
        albumPageModel2 = (i4 & 1024) != 0 ? null : albumPageModel2;
        str5 = (i4 & 2048) != 0 ? null : str5;
        str4 = (i4 & 4096) != 0 ? null : str4;
        i5 = (i4 & 8192) != 0 ? 0 : i5;
        PoiCoinLabel poiCoinLabel2 = (i4 & 16384) == 0 ? poiCoinLabel : null;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        Intrinsics.checkNotNullParameter(perfMonitor, "perfMonitor");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        this.LIZ = urlList;
        this.LIZIZ = i;
        this.LIZJ = albumPageInfo;
        this.LIZLLL = str;
        this.LJ = i2;
        this.LJFF = poiBundle2;
        this.LJI = c1015900cQz2;
        this.LJII = eventType2;
        this.LJIIIIZZ = perfMonitor;
        this.LJIIIZ = trackParams;
        this.LJIIJ = albumPageModel2;
        this.LJIIJJI = str5;
        this.LJIIL = str4;
        this.LJIILIIL = i5;
        this.LJIILJJIL = poiCoinLabel2;
    }
}
