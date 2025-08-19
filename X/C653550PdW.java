package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653550PdW {

    @SerializedName("video_id")
    public String LIZ;

    @SerializedName("video_path")
    public String LIZIZ;

    @SerializedName("video_duration")
    public long LIZJ;

    @SerializedName("video_ratio")
    public float LIZLLL;

    @SerializedName("colors_model")
    public List<C0AJX> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653550PdW)) {
            return false;
        }
        C653550PdW c653550PdW = (C653550PdW) obj;
        return Intrinsics.areEqual(this.LIZ, c653550PdW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c653550PdW.LIZIZ) && this.LIZJ == c653550PdW.LIZJ && Float.compare(this.LIZLLL, c653550PdW.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c653550PdW.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int iFloatToIntBits = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        List<C0AJX> list = this.LJ;
        return iFloatToIntBits + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSourceModel(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoFilePath=");
        sb.append(this.LIZIZ);
        sb.append(", videoDuration=");
        sb.append(this.LIZJ);
        sb.append(", videoRatio=");
        sb.append(this.LIZLLL);
        sb.append(", colorList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0AJX> LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public final void LJIIJ() {
        this.LIZLLL = 1.7777778f;
    }

    public final void LJI(List<C0AJX> list) {
        this.LJ = list;
    }

    public final void LJII(long j) {
        this.LIZJ = j;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public static C653550PdW LIZ(C653550PdW c653550PdW) {
        String videoId = c653550PdW.LIZ;
        String str = c653550PdW.LIZIZ;
        long j = c653550PdW.LIZJ;
        float f = c653550PdW.LIZLLL;
        List<C0AJX> list = c653550PdW.LJ;
        c653550PdW.getClass();
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        return new C653550PdW(videoId, str, j, f, list);
    }

    public C653550PdW(String videoId, String str, long j, float f, List<C0AJX> list) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.LIZ = videoId;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = f;
        this.LJ = list;
    }
}
