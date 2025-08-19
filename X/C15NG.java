package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15NG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NG {

    @SerializedName("bind_show_gray_report_ratio")
    public final double LIZ;

    @SerializedName("bind_show_online_report_ratio")
    public final double LIZIZ;

    @SerializedName("sync_show_gray_report_ratio")
    public final double LIZJ;

    @SerializedName("sync_show_online_report_ratio")
    public final double LIZLLL;

    @SerializedName("sync_show_enable")
    public final boolean LJ;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15NG) {
            return CheckNpe.checkEqual(((C15NG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakShowReportSettings$ShowReportConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final double LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final double LJ() {
        return this.LIZJ;
    }

    public final double LJFF() {
        return this.LIZLLL;
    }

    public C15NG() {
        this(0.001d, 1.0E-5d, 0.1d, 1.0E-4d, true);
    }

    public C15NG(double d, double d2, double d3, double d4, boolean z) {
        this.LIZ = d;
        this.LIZIZ = d2;
        this.LIZJ = d3;
        this.LIZLLL = d4;
        this.LJ = z;
    }
}
