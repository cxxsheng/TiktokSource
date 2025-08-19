package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ixigua.create.publish.video.coverpick.other.CanvasFillType;
import com.ixigua.create.publish.video.coverpick.other.entity.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770200w3b extends AbstractC1770390w3u {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public long LJ;
    public final long LJFF;
    public final long LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final int LJIILJJIL;
    public float LJIILL;
    public final double LJIILLIIL;
    public final String LJIIZILJ;
    public final int LJIJ;
    public final String LJIJI;
    public final String LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public int LJJ;
    public final float LJJI;
    public final float LJJIFFI;
    public final CanvasFillType LJJII;
    public final float LJJIII;
    public final int LJJIIJ;
    public final int LJJIIJZLJL;
    public final transient Integer LJJIIZ;
    public final transient Integer LJJIIZI;
    public final boolean LJJIJ;
    public final ImageInfo LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final C1987107je LJJIJLIJ;
    public final String LJJIL;
    public final String LJJIZ;
    public final String LJJJ;
    public final float LJJJI;
    public final float LJJJIL;
    public final String LJJJJ;

    public C1770200w3b() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1770200w3b)) {
            return false;
        }
        C1770200w3b c1770200w3b = (C1770200w3b) obj;
        return Intrinsics.areEqual(this.LIZ, c1770200w3b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1770200w3b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1770200w3b.LIZJ) && this.LIZLLL == c1770200w3b.LIZLLL && this.LJ == c1770200w3b.LJ && this.LJFF == c1770200w3b.LJFF && this.LJI == c1770200w3b.LJI && this.LJII == c1770200w3b.LJII && this.LJIIIIZZ == c1770200w3b.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1770200w3b.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1770200w3b.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1770200w3b.LJIIJJI) && this.LJIIL == c1770200w3b.LJIIL && this.LJIILIIL == c1770200w3b.LJIILIIL && this.LJIILJJIL == c1770200w3b.LJIILJJIL && Float.compare(this.LJIILL, c1770200w3b.LJIILL) == 0 && Double.compare(this.LJIILLIIL, c1770200w3b.LJIILLIIL) == 0 && Intrinsics.areEqual(this.LJIIZILJ, c1770200w3b.LJIIZILJ) && this.LJIJ == c1770200w3b.LJIJ && Intrinsics.areEqual(this.LJIJI, c1770200w3b.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1770200w3b.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1770200w3b.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1770200w3b.LJIL) && this.LJJ == c1770200w3b.LJJ && Float.compare(this.LJJI, c1770200w3b.LJJI) == 0 && Float.compare(this.LJJIFFI, c1770200w3b.LJJIFFI) == 0 && this.LJJII == c1770200w3b.LJJII && Float.compare(this.LJJIII, c1770200w3b.LJJIII) == 0 && this.LJJIIJ == c1770200w3b.LJJIIJ && this.LJJIIJZLJL == c1770200w3b.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, c1770200w3b.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c1770200w3b.LJJIIZI) && this.LJJIJ == c1770200w3b.LJJIJ && Intrinsics.areEqual(this.LJJIJIIJI, c1770200w3b.LJJIJIIJI) && Intrinsics.areEqual(this.LJJIJIIJIL, c1770200w3b.LJJIJIIJIL) && this.LJJIJIL == c1770200w3b.LJJIJIL && this.LJJIJL == c1770200w3b.LJJIJL && Intrinsics.areEqual(this.LJJIJLIJ, c1770200w3b.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, c1770200w3b.LJJIL) && Intrinsics.areEqual(this.LJJIZ, c1770200w3b.LJJIZ) && Intrinsics.areEqual(this.LJJJ, c1770200w3b.LJJJ) && Float.compare(this.LJJJI, c1770200w3b.LJJJI) == 0 && Float.compare(this.LJJJIL, c1770200w3b.LJJJIL) == 0 && Intrinsics.areEqual(this.LJJJJ, c1770200w3b.LJJJJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJI;
        int iHashCode4 = (((((((((((((((((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31) + Float.floatToIntBits(this.LJIILL)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJIILLIIL);
        int iHashCode5 = (((((((((((((((((((((((((((iHashCode4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LJIIZILJ.hashCode()) * 31) + this.LJIJ) * 31) + this.LJIJI.hashCode()) * 31) + this.LJIJJ.hashCode()) * 31) + this.LJIJJLI.hashCode()) * 31) + this.LJIL.hashCode()) * 31) + this.LJJ) * 31) + Float.floatToIntBits(this.LJJI)) * 31) + Float.floatToIntBits(this.LJJIFFI)) * 31) + this.LJJII.hashCode()) * 31) + Float.floatToIntBits(this.LJJIII)) * 31) + this.LJJIIJ) * 31) + this.LJJIIJZLJL) * 31;
        Integer num = this.LJJIIZ;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJJIIZI;
        int iHashCode7 = (((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJJIJ ? 1231 : 1237)) * 31;
        ImageInfo imageInfo = this.LJJIJIIJI;
        int iHashCode8 = (iHashCode7 + (imageInfo == null ? 0 : imageInfo.hashCode())) * 31;
        String str3 = this.LJJIJIIJIL;
        int iHashCode9 = (((((iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJJIJIL ? 1231 : 1237)) * 31) + (this.LJJIJL ? 1231 : 1237)) * 31;
        C1987107je c1987107je = this.LJJIJLIJ;
        int iHashCode10 = (iHashCode9 + (c1987107je == null ? 0 : c1987107je.hashCode())) * 31;
        String str4 = this.LJJIL;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJJIZ;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJJJ;
        int iHashCode13 = (((((iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31) + Float.floatToIntBits(this.LJJJI)) * 31) + Float.floatToIntBits(this.LJJJIL)) * 31;
        String str7 = this.LJJJJ;
        return iHashCode13 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "VideoSegment(id=" + this.LIZ + ", materialId=" + this.LIZIZ + ", materialName=" + this.LIZJ + ", duration=" + this.LIZLLL + ", sourceDuration=" + this.LJ + ", sourceStartTime=" + this.LJFF + ", targetStartTime=" + this.LJI + ", trackIndex=" + this.LJII + ", veTrackIndex=" + this.LJIIIIZZ + ", segmentType=" + this.LJIIIZ + ", metaType=" + this.LJIIJ + ", path=" + this.LJIIJJI + ", width=" + this.LJIIL + ", height=" + this.LJIILIIL + ", rotation=" + this.LJIILJJIL + ", scale=" + this.LJIILL + ", speed=" + this.LJIILLIIL + ", canvasBackgroundType=" + this.LJIIZILJ + ", canvasBackgroundColor=" + this.LJIJ + ", canvasBackgroundImageId=" + this.LJIJI + ", canvasBackgroundImagePath=" + this.LJIJJ + ", canvasBackgroundCustomImagePath=" + this.LJIJJLI + ", audioCameraPath=" + this.LJIL + ", cameraAudioTrackIndex=" + this.LJJ + ", transformX=" + this.LJJI + ", transformY=" + this.LJJIFFI + ", fillType=" + this.LJJII + ", volume=" + this.LJJIII + ", fadeInTime=" + this.LJJIIJ + ", fadeOutTime=" + this.LJJIIJZLJL + ", fadeFilterIndex=" + this.LJJIIZ + ", voiceChangeFilterIndex=" + this.LJJIIZI + ", noiseSuppress=" + this.LJJIJ + ", imageInfo=" + this.LJJIJIIJI + ", reversePath=" + this.LJJIJIIJIL + ", isReverse=" + this.LJJIJIL + ", isOriginSource=" + this.LJJIJL + ", loudnessInfo=" + this.LJJIJLIJ + ", propEffectID=" + this.LJJIL + ", propWonderfulMoment=" + this.LJJIZ + ", propPublishTitle=" + this.LJJJ + ", mvBgmVolume=" + this.LJJJI + ", mvOriginVolume=" + this.LJJJIL + ", materialCoverUri=" + this.LJJJJ + ')';
    }

    public C1770200w3b(int i) {
        CanvasFillType fillType = CanvasFillType.AUTO_RESIZE;
        Intrinsics.checkNotNullParameter(fillType, "fillType");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = -1;
        this.LJIIIIZZ = -1;
        this.LJIIIZ = UGCMonitor.TYPE_VIDEO;
        this.LJIIJ = UGCMonitor.TYPE_VIDEO;
        this.LJIIJJI = "";
        this.LJIIL = 0;
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
        this.LJIILL = 1.0f;
        this.LJIILLIIL = 1.0d;
        this.LJIIZILJ = "canvas_color";
        this.LJIJ = -16777215;
        this.LJIJI = "";
        this.LJIJJ = "";
        this.LJIJJLI = "";
        this.LJIL = "";
        this.LJJ = 0;
        this.LJJI = 0.0f;
        this.LJJIFFI = 0.0f;
        this.LJJII = fillType;
        this.LJJIII = 1.0f;
        this.LJJIIJ = 0;
        this.LJJIIJZLJL = 0;
        this.LJJIIZ = null;
        this.LJJIIZI = null;
        this.LJJIJ = false;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = "";
        this.LJJIJIL = false;
        this.LJJIJL = true;
        this.LJJIJLIJ = null;
        this.LJJIL = "";
        this.LJJIZ = "";
        this.LJJJ = "";
        this.LJJJI = 1.0f;
        this.LJJJIL = 2.0f;
        this.LJJJJ = "";
    }
}
