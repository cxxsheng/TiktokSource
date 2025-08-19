package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301911Ewk {

    @SerializedName("last_trigger_req_time")
    public long LIZ;

    @SerializedName("last_bubble_msg_type")
    public int LIZIZ;

    @SerializedName("last_bubble_msg_sub_type")
    public int LIZJ;

    @SerializedName("last_bubble_msg_time")
    public long LIZLLL;

    @SerializedName("msg_showed_times")
    public List<C965330b7Q> LJ;

    public final Object[] LJFF() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301911Ewk) {
            return CheckNpe.checkEqual(((C2301911Ewk) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TriggerApiFrequencyParams:%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final List<C965330b7Q> LJ() {
        return this.LJ;
    }

    public C2301911Ewk() {
        this(0L, 0, 0, 0L, new ArrayList());
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(long j) {
        this.LIZLLL = j;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIIZ(long j) {
        this.LIZ = j;
    }

    public C2301911Ewk(long j, int i, int i2, long j2, List<C965330b7Q> msgShowedTimes) {
        Intrinsics.checkNotNullParameter(msgShowedTimes, "msgShowedTimes");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j2;
        this.LJ = msgShowedTimes;
    }
}
