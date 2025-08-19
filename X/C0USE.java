package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USE {

    @SerializedName("enable_fmp_boost")
    public final int LIZ;

    @SerializedName("enable_scroll_gc_inhibition")
    public final int LIZIZ;

    @SerializedName("enable_scroll_hardware_boost")
    public final int LIZJ;

    @SerializedName("hardware_boost_duration")
    public long LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USE) {
            return CheckNpe.checkEqual(((C0USE) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JatoConfig:%s,%s,%s,%s", LJ());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C0USE() {
        this(0, 0, 0, 0L);
    }

    public C0USE(int i, int i2, int i3, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = j;
    }
}
