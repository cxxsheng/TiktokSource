package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0BOG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BOG {

    @SerializedName("video_url_list")
    public List<String> LIZJ;

    @SerializedName("cover_url_list")
    public List<String> LIZLLL;

    @SerializedName("video_height")
    public final int LJ;

    @SerializedName("video_width")
    public final int LJFF;

    @SerializedName("is_top")
    public boolean LJI;

    @SerializedName("digg_count")
    public long LJII;

    @SerializedName("is_selected")
    public final boolean LJIIIIZZ;

    @SerializedName("custom_index")
    public int LJIIIZ;

    @SerializedName("play_count")
    public long LJIIJ;

    @SerializedName("cooperation_info")
    public C0BOH LJIIJJI;
    public transient Boolean LJIILJJIL;
    public transient int LJIILL;

    @SerializedName("aweme_id")
    public String LIZ = "";

    @SerializedName("desc")
    public String LIZIZ = "";
    public transient int LJIIL = -1;
    public transient int LJIILIIL = -1;

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final long LIZLLL() {
        return this.LJIIJ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJFF() {
        if (this.LJIIJJI != null) {
            return true;
        }
        return false;
    }
}
