package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BK5, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BK5 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("effective_period")
    public final int LIZIZ;

    @SerializedName("effective_card_click_time")
    public final int LIZJ;

    @SerializedName("consecutive_exit_time")
    public final int LIZLLL;

    @SerializedName("exit_c2_time")
    public final int LJ;

    @SerializedName("exit_protection_time")
    public final int LJFF;

    @SerializedName("vid")
    public final long LJI;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BK5) {
            return CheckNpe.checkEqual(((C1BK5) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandingOptimizeConfig:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LJI;
    }

    public C1BK5() {
        this(0, 7, 5, 3, 10, 14, 1L);
    }

    public C1BK5(int i, int i2, int i3, int i4, int i5, int i6, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = j;
    }
}
