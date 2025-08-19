package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0ipp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261940ipp {

    @SerializedName("sample")
    public int LIZ;

    @SerializedName("enable_boost")
    public boolean LIZJ;

    @SerializedName("scene_sample")
    public int LIZIZ = 10000;

    @SerializedName("collect_per_thousand_alloc")
    public int LIZLLL = 100;

    @SerializedName("dump_per_thousand_collect")
    public int LJ = 1000;

    @SerializedName("threshold_alloc_frequency")
    public int LJFF = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("threshold_alloc_size")
    public long LJI = 10240;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LJI;
    }
}
