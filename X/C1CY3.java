package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1CY3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1CY3 {

    @SerializedName("start_delay")
    public final long LIZ;

    @SerializedName("show_duration")
    public final long LIZIZ;

    @SerializedName("hide_delay")
    public final long LIZJ;

    @SerializedName("hide_duration")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1CY3) {
            return CheckNpe.checkEqual(((C1CY3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleJustWatchAnimConfig:%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public C1CY3() {
        this(300L, 300L, 100L, 300L);
    }

    public C1CY3(long j, long j2, long j3, long j4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
    }
}
