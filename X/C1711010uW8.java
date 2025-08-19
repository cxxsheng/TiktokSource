package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711010uW8 {

    @SerializedName("single_time_lc_connected")
    public final long LIZ;

    @SerializedName("single_time_lc_disconnected")
    public final long LIZIZ;

    @SerializedName("group_time_lc_connected")
    public final long LIZJ;

    @SerializedName("group_time_lc_disconnected")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1711010uW8) {
            return CheckNpe.checkEqual(((C1711010uW8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMReadReceiptPollingSetting$Config:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final long LJ() {
        return this.LIZIZ;
    }

    public C1711010uW8() {
        this(10L, 2L, 10L, 2L);
    }

    public C1711010uW8(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
