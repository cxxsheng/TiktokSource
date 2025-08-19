package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0a3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924280a3D {

    @SerializedName("enable")
    public boolean LIZIZ;

    @SerializedName("show_pages")
    public List<String> LIZLLL;

    @SerializedName("start_interval")
    public long LIZ = 5;

    @SerializedName("showing_duration")
    public long LIZJ = 5;

    @SerializedName("expired_time")
    public Integer LJ = 360;

    @SerializedName("show_again")
    public Boolean LJFF = Boolean.FALSE;

    @SerializedName("dual_enable")
    public boolean LJI = true;

    public final boolean LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZ;
    }
}
