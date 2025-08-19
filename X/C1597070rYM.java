package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0rYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597070rYM {

    @SerializedName("image_sample_enable")
    public boolean LIZ = true;

    @SerializedName("image_cache_enable")
    public boolean LIZIZ = true;

    @SerializedName("image_cache_total_mb")
    public int LIZJ = 7;

    @SerializedName("image_cache_single_kb")
    public int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("nine_patch_cache_enable")
    public boolean LJ = true;

    @SerializedName("nine_patch_cache_total_mb")
    public int LJFF = 3;

    @SerializedName("nine_patch_cache_single_kb")
    public int LJI = LivePhotoEditExperiments.DEFAULT;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJFF;
    }
}
