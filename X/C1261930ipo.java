package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;

/* renamed from: X.0ipo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1261930ipo {

    @SerializedName("sample")
    public int LIZ;

    @SerializedName("enable_boost")
    public boolean LIZJ;

    @SerializedName("gc_monitor_config")
    public List<C1262390iqY> LJII;

    @SerializedName("auto_time")
    public C969020bDN LJIIIIZZ;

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

    public final C969020bDN LIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final List<C1262390iqY> LJ() {
        return this.LJII;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJI;
    }

    public C1261930ipo() {
    }

    public final void LJIIIZ(int i) {
        this.LIZ = i;
    }

    public C1261930ipo(int i) {
        this.LIZ = i;
    }
}
