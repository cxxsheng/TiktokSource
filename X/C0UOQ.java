package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOQ {

    @SerializedName("enable_fps")
    public final boolean LIZ;

    @SerializedName("enable_evil_method")
    public final boolean LIZIZ;

    @SerializedName("enable_memory")
    public final boolean LIZJ;

    @SerializedName("enable_cpu")
    public final boolean LIZLLL;

    @SerializedName("enable_power")
    public final boolean LJ;

    @SerializedName("enable_append_data")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UOQ) {
            return CheckNpe.checkEqual(((C0UOQ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScalpelPerfSwitchConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public C0UOQ() {
        this(true, true, true, true, true, true);
    }

    public C0UOQ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
