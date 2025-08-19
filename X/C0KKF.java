package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KKF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KKF {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("heartbeat_duration")
    public int LIZIZ;

    @SerializedName("min_check_duration")
    public int LIZJ;

    @SerializedName("single_check_max_num")
    public int LIZLLL;

    @SerializedName("click_enter_room")
    public boolean LJ;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KKF) {
            return CheckNpe.checkEqual(((C0KKF) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMChatLiveStatusConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public C0KKF() {
        this(false, 300000, 150000, 20, true);
    }

    public C0KKF(boolean z, int i, int i2, int i3, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = z2;
    }
}
