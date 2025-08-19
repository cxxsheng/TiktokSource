package X;

import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352701GwT {
    public final C693630R2o<Boolean> LIZ;
    public final MediaItem LIZIZ;
    public final VideoMetaDataInfo LIZJ;
    public final boolean LIZLLL;
    public final C693630R2o<Boolean> LJ;
    public final int LJFF;
    public final long LJI;
    public final boolean LJII;
    public final C693630R2o<Boolean> LJIIIIZZ;
    public final C693630R2o<Set<String>> LJIIIZ;
    public final C693630R2o<Boolean> LJIIJ;

    public C2352701GwT() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2352701GwT)) {
            return false;
        }
        C2352701GwT c2352701GwT = (C2352701GwT) obj;
        return Intrinsics.areEqual(this.LIZ, c2352701GwT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2352701GwT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2352701GwT.LIZJ) && this.LIZLLL == c2352701GwT.LIZLLL && Intrinsics.areEqual(this.LJ, c2352701GwT.LJ) && this.LJFF == c2352701GwT.LJFF && this.LJI == c2352701GwT.LJI && this.LJII == c2352701GwT.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c2352701GwT.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2352701GwT.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2352701GwT.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        MediaItem mediaItem = this.LIZIZ;
        int iHashCode2 = (iHashCode + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31;
        VideoMetaDataInfo videoMetaDataInfo = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (videoMetaDataInfo != null ? videoMetaDataInfo.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        return ((((((((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "GenericTemplateCutState(panelShow=" + this.LIZ + ", mediaItem=" + this.LIZIZ + ", videoInfo=" + this.LIZJ + ", updateSlot=" + this.LIZLLL + ", isPlaying=" + this.LJ + ", sourceStartTime=" + this.LJFF + ", playTime=" + this.LJI + ", onPlayerPrepared=" + this.LJII + ", onPressBack=" + this.LJIIIIZZ + ", clearFrameCache=" + this.LJIIIZ + ", onFirstFrame=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2352701GwT(int i) {
        Boolean bool = Boolean.FALSE;
        this(new C693630R2o(bool), null, null, false, new C693630R2o(Boolean.TRUE), 0, 0L, false, new C693630R2o(bool), new C693630R2o(new LinkedHashSet()), new C693630R2o(bool));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2352701GwT(C693630R2o<Boolean> panelShow, MediaItem mediaItem, VideoMetaDataInfo videoMetaDataInfo, boolean z, C693630R2o<Boolean> isPlaying, int i, long j, boolean z2, C693630R2o<Boolean> onPressBack, C693630R2o<? extends Set<String>> clearFrameCache, C693630R2o<Boolean> onFirstFrame) {
        Intrinsics.checkNotNullParameter(panelShow, "panelShow");
        Intrinsics.checkNotNullParameter(isPlaying, "isPlaying");
        Intrinsics.checkNotNullParameter(onPressBack, "onPressBack");
        Intrinsics.checkNotNullParameter(clearFrameCache, "clearFrameCache");
        Intrinsics.checkNotNullParameter(onFirstFrame, "onFirstFrame");
        this.LIZ = panelShow;
        this.LIZIZ = mediaItem;
        this.LIZJ = videoMetaDataInfo;
        this.LIZLLL = z;
        this.LJ = isPlaying;
        this.LJFF = i;
        this.LJI = j;
        this.LJII = z2;
        this.LJIIIIZZ = onPressBack;
        this.LJIIIZ = clearFrameCache;
        this.LJIIJ = onFirstFrame;
    }

    public static C2352701GwT LIZ(C2352701GwT c2352701GwT, C693630R2o c693630R2o, MediaItem mediaItem, VideoMetaDataInfo videoMetaDataInfo, boolean z, C693630R2o c693630R2o2, int i, long j, boolean z2, C693630R2o c693630R2o3, C693630R2o c693630R2o4, int i2) {
        C693630R2o<Boolean> onFirstFrame;
        C693630R2o clearFrameCache = c693630R2o4;
        C693630R2o onPressBack = c693630R2o3;
        boolean z3 = z2;
        long j2 = j;
        int i3 = i;
        C693630R2o isPlaying = c693630R2o2;
        boolean z4 = z;
        VideoMetaDataInfo videoMetaDataInfo2 = videoMetaDataInfo;
        MediaItem mediaItem2 = mediaItem;
        C693630R2o panelShow = c693630R2o;
        if ((i2 & 1) != 0) {
            panelShow = c2352701GwT.LIZ;
        }
        if ((i2 & 2) != 0) {
            mediaItem2 = c2352701GwT.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            videoMetaDataInfo2 = c2352701GwT.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z4 = c2352701GwT.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            isPlaying = c2352701GwT.LJ;
        }
        if ((i2 & 32) != 0) {
            i3 = c2352701GwT.LJFF;
        }
        if ((i2 & 64) != 0) {
            j2 = c2352701GwT.LJI;
        }
        if ((i2 & 128) != 0) {
            z3 = c2352701GwT.LJII;
        }
        if ((i2 & 256) != 0) {
            onPressBack = c2352701GwT.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            clearFrameCache = c2352701GwT.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            onFirstFrame = c2352701GwT.LJIIJ;
        } else {
            onFirstFrame = null;
        }
        c2352701GwT.getClass();
        Intrinsics.checkNotNullParameter(panelShow, "panelShow");
        Intrinsics.checkNotNullParameter(isPlaying, "isPlaying");
        Intrinsics.checkNotNullParameter(onPressBack, "onPressBack");
        Intrinsics.checkNotNullParameter(clearFrameCache, "clearFrameCache");
        Intrinsics.checkNotNullParameter(onFirstFrame, "onFirstFrame");
        return new C2352701GwT(panelShow, mediaItem2, videoMetaDataInfo2, z4, isPlaying, i3, j2, z3, onPressBack, clearFrameCache, onFirstFrame);
    }
}
