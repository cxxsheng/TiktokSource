package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963180b3x {

    @SerializedName("enable_slo_report")
    public final boolean LIZ;

    @SerializedName("achieve_consistency_report_delay_s")
    public final long LIZIZ;

    @SerializedName("pet_widget_report_delay_s")
    public final long LIZJ;

    @SerializedName("achieve_page_open_report_delay_s")
    public final long LIZLLL;

    @SerializedName("pet_widget_show_report_ratio")
    public final float LJ;

    @SerializedName("achieve_page_open_report_ratio")
    public final float LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963180b3x) {
            return CheckNpe.checkEqual(((C963180b3x) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMPetSLOReportSettings$SLOReportConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final float LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public final float LJI() {
        return this.LJ;
    }

    public C963180b3x() {
        this(true, 20L, 20L, 20L, 0.1f, 1.0f);
    }

    public C963180b3x(boolean z, long j, long j2, long j3, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = f;
        this.LJFF = f2;
    }
}
