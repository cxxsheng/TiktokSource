package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857670yKg {

    @SerializedName("reduce_step_cost")
    public final boolean LIZ;

    @SerializedName("reduce_thread_switch")
    public final boolean LIZIZ;

    @SerializedName("run_auto_more_after_first_frame")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1857670yKg) {
            return CheckNpe.checkEqual(((C1857670yKg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMTabPercentTailOptExp$IMTabPercentTailOptExpConfig:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C1857670yKg() {
        this(false, false, false);
    }

    public C1857670yKg(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
