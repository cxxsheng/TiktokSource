package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708660RkD {

    @SerializedName("duet_video_path")
    @DraftTransMark(absolute2Relative = false, relative2Absolute = true)
    public String LIZ;

    @SerializedName("duet_audio_path")
    public String LIZIZ;

    @SerializedName("duet_video_width")
    public final int LIZJ;

    @SerializedName("duet_video_height")
    public final int LIZLLL;

    @SerializedName("duet_layout_mode")
    public final String LJ;

    @SerializedName("duet_layout_direction")
    public final int LJFF;

    @SerializedName("duet_origin")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C708660RkD)) {
            return false;
        }
        C708660RkD c708660RkD = (C708660RkD) obj;
        return Intrinsics.areEqual(this.LIZ, c708660RkD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c708660RkD.LIZIZ) && this.LIZJ == c708660RkD.LIZJ && this.LIZLLL == c708660RkD.LIZLLL && Intrinsics.areEqual(this.LJ, c708660RkD.LJ) && this.LJFF == c708660RkD.LJFF && Intrinsics.areEqual(this.LJI, c708660RkD.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetExtraInfo(duetVideoPath=");
        sb.append(this.LIZ);
        sb.append(", duetAudioPath=");
        sb.append(this.LIZIZ);
        sb.append(", duetVideoWidth=");
        sb.append(this.LIZJ);
        sb.append(", duetVideoHeight=");
        sb.append(this.LIZLLL);
        sb.append(", duetLayoutMode=");
        sb.append(this.LJ);
        sb.append(", duetLayoutDirection=");
        sb.append(this.LJFF);
        sb.append(", duetOriginId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public C708660RkD() {
        this("", "", 0, 0, "", 0, "");
    }

    public C708660RkD(String duetVideoPath, String duetAudioPath, int i, int i2, String duetLayoutMode, int i3, String str) {
        Intrinsics.checkNotNullParameter(duetVideoPath, "duetVideoPath");
        Intrinsics.checkNotNullParameter(duetAudioPath, "duetAudioPath");
        Intrinsics.checkNotNullParameter(duetLayoutMode, "duetLayoutMode");
        this.LIZ = duetVideoPath;
        this.LIZIZ = duetAudioPath;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = duetLayoutMode;
        this.LJFF = i3;
        this.LJI = str;
    }
}
