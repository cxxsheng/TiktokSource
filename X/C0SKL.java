package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.model.DraftVideoSegment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Try to use EditPreviewInfo instead")
/* renamed from: X.0SKL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SKL {

    @SerializedName("preview_width")
    public int LIZ;

    @SerializedName("preview_height")
    public int LIZIZ;

    @SerializedName("video_segment_list")
    public List<DraftVideoSegment> LIZJ;

    @SerializedName("volume")
    public float LIZLLL;

    @SerializedName("fps")
    public int LJ;

    @SerializedName("scene_in")
    public int LJFF;

    @SerializedName("scene_out")
    public int LJI;

    @SerializedName("draftDir")
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SKL)) {
            return false;
        }
        C0SKL c0skl = (C0SKL) obj;
        return this.LIZ == c0skl.LIZ && this.LIZIZ == c0skl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0skl.LIZJ) && Float.compare(this.LIZLLL, c0skl.LIZLLL) == 0 && this.LJ == c0skl.LJ && this.LJFF == c0skl.LJFF && this.LJI == c0skl.LJI && Intrinsics.areEqual(this.LJII, c0skl.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftPreviewConfigure(previewWidth=");
        sb.append(this.LIZ);
        sb.append(", previewHeight=");
        sb.append(this.LIZIZ);
        sb.append(", videoSegments=");
        sb.append(this.LIZJ);
        sb.append(", mVolume=");
        sb.append(this.LIZLLL);
        sb.append(", mFps=");
        sb.append(this.LJ);
        sb.append(", sceneIn=");
        sb.append(this.LJFF);
        sb.append(", sceneOut=");
        sb.append(this.LJI);
        sb.append(", draftDir=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final List<DraftVideoSegment> LIZJ() {
        return this.LIZJ;
    }

    public C0SKL() {
        this(576, 1024, new ArrayList(), 0.0f, -1, 0, 0, null);
    }

    public final void LIZLLL(List<DraftVideoSegment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public C0SKL(int i, int i2, List<DraftVideoSegment> videoSegments, float f, int i3, int i4, int i5, String str) {
        Intrinsics.checkNotNullParameter(videoSegments, "videoSegments");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = videoSegments;
        this.LIZLLL = f;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = str;
    }
}
