package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0AiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274410AiS {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("first_room_refresh_enable")
    public boolean LIZIZ;

    @SerializedName("timer_refresh_enable")
    public boolean LJ;

    @SerializedName("limit_time_list")
    public List<Integer> LJII;

    @SerializedName("first_room_duration_threshold")
    public long LIZJ = 30000;

    @SerializedName("refresh_interval")
    public long LIZLLL = 180000;

    @SerializedName("timer_refresh_interval")
    public long LJFF = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("max_refresh_count")
    public int LJI = 2;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJ;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }
}
