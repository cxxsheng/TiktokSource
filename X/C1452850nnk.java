package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452850nnk {

    @SerializedName("message_filter")
    public final int LIZ;

    @SerializedName("enable_limit")
    public final boolean LIZIZ;

    @SerializedName("room_max_times")
    public final int LIZJ;

    @SerializedName("day_max_times")
    public final int LIZLLL;

    @SerializedName("over_handle_times")
    public final int LJ;

    @SerializedName("over_handle_day")
    public final long LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1452850nnk) {
            return CheckNpe.checkEqual(((C1452850nnk) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageGroupFilter:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public C1452850nnk() {
        this(0, false, 0, 0, 0, 0L);
    }

    public C1452850nnk(int i, boolean z, int i2, int i3, int i4, long j) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = j;
    }
}
