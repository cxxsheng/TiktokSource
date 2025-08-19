package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.0sjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642370sjQ {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("asset_download_enable")
    public boolean LJ;

    @SerializedName("default_select_enable")
    public boolean LJI;

    @SerializedName("interval")
    public long LIZIZ = 30000;

    @SerializedName("max_preload")
    public int LIZJ = 30;

    @SerializedName("sync_max_count")
    public int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("download_interval")
    public long LJFF = 300;

    public final boolean LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJI;
    }
}
