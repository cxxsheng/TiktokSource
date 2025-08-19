package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01IJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IJ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("error_max_count")
    public final int LIZIZ;

    @SerializedName("need_collect_data")
    public final boolean LIZJ;

    @SerializedName("application_check_interval")
    public final long LIZLLL;

    @SerializedName("activity_check_interval")
    public final long LJ;

    @SerializedName("enable_history_data_upload")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01IJ) {
            return CheckNpe.checkEqual(((C01IJ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScalpelLaunchAutoStartConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C01IJ() {
        this(false, 3, false, PageSessionHandleDelay.DEFAULT, 4000L, false);
    }

    public C01IJ(boolean z, int i, boolean z2, long j, long j2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = z3;
    }
}
