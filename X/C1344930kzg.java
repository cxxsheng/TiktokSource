package X;

import com.ss.android.ugc.aweme.discover.absettings.HotSpotPostLandingAB;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.ComposerType;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344930kzg {
    public ComposerType LIZ;
    public Map<String, String> LIZIZ;
    public Map<String, String> LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public List<String> LJIILJJIL;
    public PublishCallback LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public String LJJII;
    public final Map<String, String> LJJIII;
    public FlowConfig LJJIIJ;
    public boolean LJJIIJZLJL;
    public SearchTagConfig LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;

    public C1344930kzg() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1344930kzg)) {
            return false;
        }
        C1344930kzg c1344930kzg = (C1344930kzg) obj;
        return this.LIZ == c1344930kzg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1344930kzg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1344930kzg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1344930kzg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1344930kzg.LJ) && Intrinsics.areEqual(this.LJFF, c1344930kzg.LJFF) && Intrinsics.areEqual(this.LJI, c1344930kzg.LJI) && Intrinsics.areEqual(this.LJII, c1344930kzg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1344930kzg.LJIIIIZZ) && this.LJIIIZ == c1344930kzg.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1344930kzg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1344930kzg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1344930kzg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1344930kzg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1344930kzg.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1344930kzg.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1344930kzg.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1344930kzg.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1344930kzg.LJIJ) && this.LJIJI == c1344930kzg.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1344930kzg.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1344930kzg.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1344930kzg.LJIL) && this.LJJ == c1344930kzg.LJJ && this.LJJI == c1344930kzg.LJJI && this.LJJIFFI == c1344930kzg.LJJIFFI && Intrinsics.areEqual(this.LJJII, c1344930kzg.LJJII) && Intrinsics.areEqual(this.LJJIII, c1344930kzg.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c1344930kzg.LJJIIJ) && this.LJJIIJZLJL == c1344930kzg.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, c1344930kzg.LJJIIZ) && this.LJJIIZI == c1344930kzg.LJJIIZI && this.LJJIJ == c1344930kzg.LJJIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        String str7 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILIIL;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.LJIILJJIL.hashCode()) * 31;
        PublishCallback publishCallback = this.LJIILL;
        int iHashCode12 = (iHashCode11 + (publishCallback == null ? 0 : publishCallback.hashCode())) * 31;
        String str11 = this.LJIILLIIL;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIZILJ;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIJ;
        int iHashCode15 = (((iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        String str14 = this.LJIJJ;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIJJLI;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJIL;
        int iHashCode18 = (((((((iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31;
        String str17 = this.LJJII;
        int iHashCode19 = (((iHashCode18 + (str17 == null ? 0 : str17.hashCode())) * 31) + this.LJJIII.hashCode()) * 31;
        FlowConfig flowConfig = this.LJJIIJ;
        int iHashCode20 = (((iHashCode19 + (flowConfig == null ? 0 : flowConfig.hashCode())) * 31) + (this.LJJIIJZLJL ? 1231 : 1237)) * 31;
        SearchTagConfig searchTagConfig = this.LJJIIZ;
        return ((((iHashCode20 + (searchTagConfig != null ? searchTagConfig.hashCode() : 0)) * 31) + (this.LJJIIZI ? 1231 : 1237)) * 31) + (this.LJJIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "SearchMixComposerParams(type=" + this.LIZ + ", searchParams=" + this.LIZIZ + ", hotSpotParms=" + this.LIZJ + ", sentence=" + this.LIZLLL + ", enterFrom=" + this.LJ + ", shootWay=" + this.LJFF + ", musicId=" + this.LJI + ", daoJuId=" + this.LJII + ", sentenceId=" + this.LJIIIIZZ + ", isHotSpot=" + this.LJIIIZ + ", hotSpotWord=" + this.LJIIJ + ", stickerTextInfo=" + this.LJIIJJI + ", effectId=" + this.LJIIL + ", hotSpotSentence=" + this.LJIILIIL + ", challengeList=" + this.LJIILJJIL + ", publishCallback=" + this.LJIILL + ", callbackBusinessId=" + this.LJIILLIIL + ", pushId=" + this.LJIIZILJ + ", startEnterFrom=" + this.LJIJ + ", isNote=" + this.LJIJI + ", mvId=" + this.LJIJJ + ", btm=" + this.LJIJJLI + ", challengeId=" + this.LJIL + ", isChallenge=" + this.LJJ + ", isAIEffect=" + this.LJJI + ", isPicTemplate=" + this.LJJIFFI + ", shootEnterMethod=" + this.LJJII + ", coreTrackParams=" + this.LJJIII + ", flowConfig=" + this.LJJIIJ + ", isFromInteractionStickers=" + this.LJJIIJZLJL + ", searchTagConfig=" + this.LJJIIZ + ", columnCountDefault=" + this.LJJIIZI + ", noLanding=" + this.LJJIJ + ')';
    }

    public C1344930kzg(Object obj) {
        ComposerType type = ComposerType.VIDEO_TYPE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        boolean zBooleanValue = ((Boolean) HotSpotPostLandingAB.LIZ.getValue()).booleanValue();
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = linkedHashMap;
        this.LIZJ = linkedHashMap2;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = arrayList;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = false;
        this.LJIJJ = "";
        this.LJIJJLI = "";
        this.LJIL = "";
        this.LJJ = false;
        this.LJJI = false;
        this.LJJIFFI = false;
        this.LJJII = null;
        this.LJJIII = linkedHashMap3;
        this.LJJIIJ = null;
        this.LJJIIJZLJL = false;
        this.LJJIIZ = null;
        this.LJJIIZI = false;
        this.LJJIJ = zBooleanValue;
    }
}
