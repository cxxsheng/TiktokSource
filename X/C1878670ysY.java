package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0ysY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878670ysY {

    @SerializedName("frame_time_array")
    public int LJ;

    @SerializedName("compress_width")
    public int LIZ = 320;

    @SerializedName("compress_height")
    public int LIZIZ = 640;

    @SerializedName("handle_overtime")
    public long LIZJ = 10;

    @SerializedName("image_quality")
    public int LIZLLL = 60;

    @SerializedName("ai_text_size")
    public int LJFF = 15;

    @SerializedName("ai_text_title")
    public String LJI = "拍图配文";

    @SerializedName("ai_text_title_guide")
    public String LJII = "试试拍图配文";

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextConfig(cropImageWidth=");
        sb.append(this.LIZ);
        sb.append(", cropImageHeight=");
        sb.append(this.LIZIZ);
        sb.append(", handleOvertime=");
        sb.append(this.LIZJ);
        sb.append(", imageQuality=");
        sb.append(this.LIZLLL);
        sb.append(", cropTimeArray=");
        sb.append(this.LJ);
        sb.append(", aiTextTitle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
