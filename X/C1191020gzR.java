package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.search.episode.IEpisodeProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191020gzR {
    public final FragmentActivity LIZ;
    public final IEpisodeProvider.EpisodeType LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final EpisodeData LJIIIZ;
    public final InterfaceC1191180gzh LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1191020gzR)) {
            return false;
        }
        C1191020gzR c1191020gzR = (C1191020gzR) obj;
        return Intrinsics.areEqual(this.LIZ, c1191020gzR.LIZ) && this.LIZIZ == c1191020gzR.LIZIZ && this.LIZJ == c1191020gzR.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1191020gzR.LIZLLL) && this.LJ == c1191020gzR.LJ && this.LJFF == c1191020gzR.LJFF && this.LJI == c1191020gzR.LJI && Intrinsics.areEqual(this.LJII, c1191020gzR.LJII) && this.LJIIIIZZ == c1191020gzR.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1191020gzR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1191020gzR.LJIIJ) && this.LJIIJJI == c1191020gzR.LJIIJJI && this.LJIIL == c1191020gzR.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        EpisodeData episodeData = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (episodeData == null ? 0 : episodeData.hashCode())) * 31;
        InterfaceC1191180gzh interfaceC1191180gzh = this.LJIIJ;
        return ((((iHashCode2 + (interfaceC1191180gzh != null ? interfaceC1191180gzh.hashCode() : 0)) * 31) + this.LJIIJJI) * 31) + this.LJIIL;
    }

    public final String toString() {
        return "EpisodeDialogParam(activity=" + this.LIZ + ", type=" + this.LIZIZ + ", count=" + this.LIZJ + ", title=" + this.LIZLLL + ", hasMore=" + this.LJ + ", isFinished=" + this.LJFF + ", mpId=" + this.LJI + ", albumId=" + this.LJII + ", schemaType=" + this.LJIIIIZZ + ", newstEpisode=" + this.LJIIIZ + ", listener=" + this.LJIIJ + ", albumStatus=" + this.LJIIJJI + ", mediumType=" + this.LJIIL + ')';
    }

    public C1191020gzR(FragmentActivity activity, IEpisodeProvider.EpisodeType type, int i, String title, boolean z, boolean z2, int i2, String albumId, int i3, EpisodeData episodeData, InterfaceC1191180gzh interfaceC1191180gzh, int i4, int i5) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        this.LIZ = activity;
        this.LIZIZ = type;
        this.LIZJ = i;
        this.LIZLLL = title;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i2;
        this.LJII = albumId;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = episodeData;
        this.LJIIJ = interfaceC1191180gzh;
        this.LJIIJJI = i4;
        this.LJIIL = i5;
    }
}
