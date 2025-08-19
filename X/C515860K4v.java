package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0K4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515860K4v {

    @SerializedName("enable_opt")
    public boolean LIZ;

    @SerializedName("merge_enter_room_opt")
    public boolean LIZIZ;

    @SerializedName("enable_enter_room_opt")
    public boolean LIZJ;

    @SerializedName("heartbeat_duration")
    public int LIZLLL;

    @SerializedName("min_check_duration")
    public int LJ;

    @SerializedName("min_request_duration")
    public int LJFF;

    @SerializedName("access_check_max_num")
    public int LJI;

    @SerializedName("valid_access_duration")
    public long LJII;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Long.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C515860K4v) {
            return CheckNpe.checkEqual(((C515860K4v) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMListFetchLiveStatusConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final long LJIIIIZZ() {
        return this.LJII;
    }

    public C515860K4v() {
        this(false, false, false, 300000, 150000, 60000, 3, 172800000L);
    }

    public C515860K4v(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = j;
    }
}
