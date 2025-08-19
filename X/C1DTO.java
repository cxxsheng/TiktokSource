package X;

import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DTO, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DTO {
    public final C1DU3 LIZ;
    public final InterfaceC2260471DSw LIZIZ;
    public final C1DTC LIZJ;
    public final InterfaceC2260781DUb LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final long LJI;
    public final MusicEditMobParams LJII;
    public final Map<String, String> LJIIIIZZ;
    public final RecommendForChooseMusic LJIIIZ;
    public final List<MusicBuzModel> LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1DTO)) {
            return false;
        }
        C1DTO c1dto = (C1DTO) obj;
        return Intrinsics.areEqual(this.LIZ, c1dto.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1dto.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1dto.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1dto.LIZLLL) && this.LJ == c1dto.LJ && Intrinsics.areEqual(this.LJFF, c1dto.LJFF) && this.LJI == c1dto.LJI && Intrinsics.areEqual(this.LJII, c1dto.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1dto.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1dto.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1dto.LJIIJ) && this.LJIIJJI == c1dto.LJIIJJI && this.LJIIL == c1dto.LJIIL && this.LJIILIIL == c1dto.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1dto.LJIILJJIL) && this.LJIILL == c1dto.LJIILL;
    }

    public final int hashCode() {
        C1DU3 c1du3 = this.LIZ;
        int iHashCode = (c1du3 == null ? 0 : c1du3.hashCode()) * 31;
        InterfaceC2260471DSw interfaceC2260471DSw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC2260471DSw == null ? 0 : interfaceC2260471DSw.hashCode())) * 31;
        C1DTC c1dtc = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1dtc == null ? 0 : c1dtc.hashCode())) * 31;
        InterfaceC2260781DUb interfaceC2260781DUb = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (interfaceC2260781DUb == null ? 0 : interfaceC2260781DUb.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        long j = this.LJI;
        int iHashCode6 = (((((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJII.hashCode()) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        RecommendForChooseMusic recommendForChooseMusic = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (recommendForChooseMusic == null ? 0 : recommendForChooseMusic.hashCode())) * 31;
        List<MusicBuzModel> list = this.LJIIJ;
        int iHashCode9 = (((((((iHashCode8 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31;
        String str2 = this.LJIILJJIL;
        return ((iHashCode9 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJIILL ? 1231 : 1237);
    }

    public final String toString() {
        return "ConfigData(onMusicItemListener=" + this.LIZ + ", onMusicPanelListClickListener=" + this.LIZIZ + ", musicContentViewListener=" + this.LIZJ + ", onPanelListPreShowListener=" + this.LIZLLL + ", isFromEdit=" + this.LJ + ", banMusicId=" + this.LJFF + ", videoDuration=" + this.LJI + ", musicEditMobParams=" + this.LJII + ", musicExtraMobParams=" + this.LJIIIIZZ + ", recommendTagMusic=" + this.LJIIIZ + ", topMusicList=" + this.LJIIJ + ", enableImageBeat=" + this.LJIIJJI + ", shouldSelectedMusicInsetIntoRec=" + this.LJIIL + ", musicTab=" + this.LJIILIIL + ", recommendFrameUploadResult=" + this.LJIILJJIL + ", enableUseButton=" + this.LJIILL + ')';
    }

    public C1DTO(C1DU3 c1du3, InterfaceC2260471DSw interfaceC2260471DSw, C1DTC c1dtc, InterfaceC2260781DUb interfaceC2260781DUb, boolean z, String str, long j, MusicEditMobParams musicEditMobParams, Map<String, String> map, RecommendForChooseMusic recommendForChooseMusic, List<MusicBuzModel> list, boolean z2, boolean z3, int i, String str2, boolean z4) {
        Intrinsics.checkNotNullParameter(musicEditMobParams, "musicEditMobParams");
        this.LIZ = c1du3;
        this.LIZIZ = interfaceC2260471DSw;
        this.LIZJ = c1dtc;
        this.LIZLLL = interfaceC2260781DUb;
        this.LJ = z;
        this.LJFF = str;
        this.LJI = j;
        this.LJII = musicEditMobParams;
        this.LJIIIIZZ = map;
        this.LJIIIZ = recommendForChooseMusic;
        this.LJIIJ = list;
        this.LJIIJJI = z2;
        this.LJIIL = z3;
        this.LJIILIIL = i;
        this.LJIILJJIL = str2;
        this.LJIILL = z4;
    }
}
