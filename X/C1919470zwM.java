package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919470zwM {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("skip_count")
    public final int LIZIZ;

    @SerializedName("frequency_hour_count")
    public final int LIZJ;

    @SerializedName("exit_show_count")
    public final int LIZLLL;

    @SerializedName("exit_day")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919470zwM) {
            return CheckNpe.checkEqual(((C1919470zwM) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomBarFrequencyConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C1919470zwM() {
        this(false, 3, 24, 7, 5);
    }

    public C1919470zwM(boolean z, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
