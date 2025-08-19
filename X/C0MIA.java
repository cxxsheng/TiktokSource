package X;

import com.google.gson.annotations.SerializedName;
import com.ixigua.create.publish.video.coverpick.other.CanvasRatioType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIA {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public int LJI;
    public int LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public List<C1770200w3b> LJIIJ;

    @SerializedName("template_id")
    public String LJIIJJI;

    @SerializedName("is_add_template")
    public String LJIIL;

    @SerializedName("is_delete_template")
    public String LJIILIIL;
    public final CanvasRatioType LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final float LJIIZILJ;
    public final float LJIJ;
    public final boolean LJIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MIA)) {
            return false;
        }
        C0MIA c0mia = (C0MIA) obj;
        return Intrinsics.areEqual(this.LIZ, c0mia.LIZ) && this.LIZIZ == c0mia.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0mia.LIZJ) && this.LIZLLL == c0mia.LIZLLL && this.LJ == c0mia.LJ && this.LJFF == c0mia.LJFF && this.LJI == c0mia.LJI && this.LJII == c0mia.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0mia.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0mia.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0mia.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0mia.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0mia.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0mia.LJIILIIL) && this.LJIILJJIL == c0mia.LJIILJJIL && this.LJIILL == c0mia.LJIILL && this.LJIILLIIL == c0mia.LJIILLIIL && Float.compare(this.LJIIZILJ, c0mia.LJIIZILJ) == 0 && Float.compare(this.LJIJ, c0mia.LJIJ) == 0 && this.LJIJI == c0mia.LJIJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j2 = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        int iHashCode3 = (((((((((((((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        String str = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        return ((((((((((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL) * 31) + this.LJIILLIIL) * 31) + Float.floatToIntBits(this.LJIIZILJ)) * 31) + Float.floatToIntBits(this.LJIJ)) * 31) + (this.LJIJI ? 1231 : 1237);
    }

    public final String toString() {
        return "Project(id=" + this.LIZ + ", taskId=" + this.LIZIZ + ", name=" + this.LIZJ + ", duration=" + this.LIZLLL + ", updateTime=" + this.LJ + ", videoMute=" + this.LJFF + ", canvasWidth=" + this.LJI + ", canvasHeight=" + this.LJII + ", coverPath=" + this.LJIIIIZZ + ", subtitleRecognitionId=" + this.LJIIIZ + ", videoSegmentList=" + this.LJIIJ + ", templateId=" + this.LJIIJJI + ", isAddTemplate=" + this.LJIIL + ", isDeleteTemplate=" + this.LJIILIIL + ", canvasRatio=" + this.LJIILJJIL + ", initVideoWidth=" + this.LJIILL + ", initVideoHeight=" + this.LJIILLIIL + ", viewWidth=" + this.LJIIZILJ + ", viewHeight=" + this.LJIJ + ", isUseCopyRightResource=" + this.LJIJI + ')';
    }

    public C0MIA() {
        this("", 0L, "", 0L, 0L, false, 0, 0, "", "", new ArrayList(), null, null, null, CanvasRatioType.ORIGIN, 0, 0, 0.0f, 0.0f, false);
    }

    public C0MIA(String id, long j, String name, long j2, long j3, boolean z, int i, int i2, String coverPath, String subtitleRecognitionId, List<C1770200w3b> videoSegmentList, String str, String str2, String str3, CanvasRatioType canvasRatio, int i3, int i4, float f, float f2, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(subtitleRecognitionId, "subtitleRecognitionId");
        Intrinsics.checkNotNullParameter(videoSegmentList, "videoSegmentList");
        Intrinsics.checkNotNullParameter(canvasRatio, "canvasRatio");
        this.LIZ = id;
        this.LIZIZ = j;
        this.LIZJ = name;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = z;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = coverPath;
        this.LJIIIZ = subtitleRecognitionId;
        this.LJIIJ = videoSegmentList;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
        this.LJIILJJIL = canvasRatio;
        this.LJIILL = i3;
        this.LJIILLIIL = i4;
        this.LJIIZILJ = f;
        this.LJIJ = f2;
        this.LJIJI = z2;
    }
}
