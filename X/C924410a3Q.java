package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0a3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924410a3Q {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("show_pages")
    public List<String> LJ;

    @SerializedName("start_interval")
    public long LIZIZ = 5;

    @SerializedName("showing_duration")
    public long LIZJ = 10;

    @SerializedName("buffer_duration")
    public long LIZLLL = 5;

    @SerializedName("not_click_count")
    public Long LJFF = 4L;

    @SerializedName("dont_show_days")
    public Long LJI = 3L;

    @SerializedName("other_not_cLick")
    public Boolean LJII = Boolean.TRUE;

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final Long LJ() {
        return this.LJFF;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LIZJ;
    }

    public final long LJII() {
        return this.LIZIZ;
    }
}
