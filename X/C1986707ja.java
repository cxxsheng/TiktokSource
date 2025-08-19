package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1986707ja {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("main_thread_bind_big")
    public final boolean LIZIZ;

    @SerializedName("need_reset_big_core")
    public final boolean LIZJ;

    @SerializedName("need_reset_priority")
    public final boolean LIZLLL;

    @SerializedName("main_thread_priority")
    public final int LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1986707ja) {
            return CheckNpe.checkEqual(((C1986707ja) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadOptV3Config:%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1986707ja() {
        this(false, false, false, false, 100);
    }

    public C1986707ja(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = i;
    }
}
