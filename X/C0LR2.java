package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LR2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR2 {

    @SerializedName("is_using")
    public final boolean LIZ;

    @SerializedName("time_window_in_sec")
    public final long LIZIZ;

    @SerializedName("no_click_count")
    public final long LIZJ;

    @SerializedName("exit_time_in_sec")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LR2) {
            return CheckNpe.checkEqual(((C0LR2) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoClickFcConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public C0LR2() {
        this(false, 86400L, 2L, 0L);
    }

    public C0LR2(boolean z, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
