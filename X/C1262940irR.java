package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.security.SecureRandom;

/* renamed from: X.0irR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262940irR {

    @SerializedName("openRate")
    public int LIZJ;

    @SerializedName("regex")
    public String LIZLLL;

    @SerializedName("open_sub_rate")
    public int LJ;

    @SerializedName("raphael_track_mmap")
    public boolean LJFF;

    @SerializedName("collect_leak")
    public boolean LJII;

    @SerializedName("collect_interval")
    public long LJIIIIZZ;

    @SerializedName("unwind_java")
    public boolean LJIIIZ;

    @SerializedName("raphael_dump_threshold")
    public int LIZ = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("raphael_dump_interval")
    public int LIZIZ = -1;

    @SerializedName("raphael_min_track_malloc_size")
    public int LJI = -1;

    public final long LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public final boolean LJII() {
        return this.LJIIIZ;
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZJ <= 0 || new SecureRandom().nextInt(this.LIZJ) == 0) {
            return true;
        }
        return false;
    }
}
