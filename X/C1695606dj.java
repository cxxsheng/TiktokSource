package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeWatchInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSGiftPannel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSPanelIcon;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1695606dj {
    public final long LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final IImageModel LJI;
    public final IImageModel LJII;
    public final String LJIIIIZZ;
    public final IBaseUser LJIIIZ;
    public final EpisodeMod LJIIJ;
    public final EpisodeWatchInfo LJIIJJI;
    public final VSPanelIcon LJIIL;
    public final VSGiftPannel LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695606dj)) {
            return false;
        }
        C1695606dj c1695606dj = (C1695606dj) obj;
        return this.LIZ == c1695606dj.LIZ && Intrinsics.areEqual(this.LIZIZ, c1695606dj.LIZIZ) && this.LIZJ == c1695606dj.LIZJ && this.LIZLLL == c1695606dj.LIZLLL && Intrinsics.areEqual(this.LJ, c1695606dj.LJ) && Intrinsics.areEqual(this.LJFF, c1695606dj.LJFF) && Intrinsics.areEqual(this.LJI, c1695606dj.LJI) && Intrinsics.areEqual(this.LJII, c1695606dj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1695606dj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1695606dj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1695606dj.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1695606dj.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1695606dj.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1695606dj.LJIILIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        int i2 = this.LIZJ ? 1231 : 1237;
        long j2 = this.LIZLLL;
        int iHashCode2 = (((((((iHashCode + i2) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        IImageModel iImageModel = this.LJI;
        int iHashCode3 = (iHashCode2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        IImageModel iImageModel2 = this.LJII;
        int iHashCode4 = (((iHashCode3 + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        IBaseUser iBaseUser = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31;
        EpisodeMod episodeMod = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (episodeMod == null ? 0 : episodeMod.hashCode())) * 31;
        EpisodeWatchInfo episodeWatchInfo = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (episodeWatchInfo == null ? 0 : episodeWatchInfo.hashCode())) * 31;
        VSPanelIcon vSPanelIcon = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (vSPanelIcon == null ? 0 : vSPanelIcon.hashCode())) * 31;
        VSGiftPannel vSGiftPannel = this.LJIILIIL;
        return iHashCode8 + (vSGiftPannel != null ? vSGiftPannel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"episodeID\":");
        sb.append(this.LIZ);
        sb.append(", \"seasonId\":");
        sb.append(this.LIZIZ);
        sb.append(", \"collected\":");
        sb.append(this.LIZJ);
        sb.append(", \"roomID\":");
        sb.append(this.LIZLLL);
        sb.append(", \"title\":\"");
        sb.append(this.LJ);
        sb.append("\", \"currentPeriod\":\"");
        sb.append(this.LJFF);
        sb.append("\", \"selectionUrl\":\"");
        sb.append(this.LJIIIIZZ);
        sb.append("\", \"owner\":");
        sb.append(this.LJIIIZ);
        sb.append(", \"mod\":");
        sb.append(this.LJIIJ);
        sb.append(", \"watchInfo\":");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1695606dj(long j, String str, boolean z, long j2, String title, String currentPeriod, IImageModel iImageModel, IImageModel iImageModel2, String selectionUrl, IBaseUser iBaseUser, EpisodeMod episodeMod, EpisodeWatchInfo episodeWatchInfo, VSPanelIcon vSPanelIcon, VSGiftPannel vSGiftPannel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currentPeriod, "currentPeriod");
        Intrinsics.checkNotNullParameter(selectionUrl, "selectionUrl");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = j2;
        this.LJ = title;
        this.LJFF = currentPeriod;
        this.LJI = iImageModel;
        this.LJII = iImageModel2;
        this.LJIIIIZZ = selectionUrl;
        this.LJIIIZ = iBaseUser;
        this.LJIIJ = episodeMod;
        this.LJIIJJI = episodeWatchInfo;
        this.LJIIL = vSPanelIcon;
        this.LJIILIIL = vSGiftPannel;
    }
}
