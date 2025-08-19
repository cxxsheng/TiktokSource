package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09He, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2387909He {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("card_is_horizontal")
    public final boolean LIZIZ;

    @SerializedName("spacing")
    public final int LIZJ;

    @SerializedName("side_margin")
    public final int LIZLLL;

    @SerializedName("column_count")
    public final int LJ;

    @SerializedName("theater_more_unique_album")
    public final boolean LJFF;

    @SerializedName("duplicate_throttle")
    public final int LJI;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2387909He) {
            return CheckNpe.checkEqual(((C2387909He) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TheaterRecommendLayoutStyleConfig:%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    public C2387909He() {
        this(false, true, 8, 16, 2, false, 20);
    }

    public C2387909He(boolean z, boolean z2, int i, int i2, int i3, boolean z3, int i4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = z3;
        this.LJI = i4;
    }
}
