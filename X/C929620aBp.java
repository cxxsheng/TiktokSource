package X;

import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0aBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929620aBp {

    @SerializedName("cpu_rate")
    public double LIZ;

    @SerializedName("avg_fps")
    public float LIZIZ;

    @SerializedName("pss_app_usage")
    public long LIZJ;

    @SerializedName("gpu_usage")
    public float LIZLLL;

    @SerializedName("anchor_uid_list")
    public Set<String> LJ = SetsKt__SetsKt.emptySet();

    @SerializedName("audience_uid_list")
    public Set<String> LJFF = SetsKt__SetsKt.emptySet();

    @SerializedName("at_least_time")
    public int LJI;

    public final Set<String> LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final Set<String> LIZJ() {
        return this.LJFF;
    }

    public final double LIZLLL() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final float LJI() {
        return this.LIZIZ;
    }
}
