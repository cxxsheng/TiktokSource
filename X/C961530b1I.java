package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961530b1I {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time_ms")
    public final long LIZIZ;

    @SerializedName("add_idle_handler_task")
    public final boolean LIZJ;

    @SerializedName("restore_when_first_page_scroll")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961530b1I) {
            return CheckNpe.checkEqual(((C961530b1I) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HpLazyMFViewPagerPageLimitData:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C961530b1I() {
        this(false, 0L, false, false);
    }

    public C961530b1I(boolean z, long j, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
