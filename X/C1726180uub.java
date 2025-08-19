package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726180uub {

    @SerializedName("other_opt_enable")
    public final boolean LIZ;

    @SerializedName("sync_frame_enable")
    public final boolean LIZIZ;

    @SerializedName("gap_worker_enable")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1726180uub) {
            return CheckNpe.checkEqual(((C1726180uub) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImConvPagePerfOpt1ExpConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1726180uub() {
        this(false, false, false);
    }

    public C1726180uub(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
