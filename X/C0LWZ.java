package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LWZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWZ {

    @SerializedName("events_scheduled_upload_span")
    public final long LIZ;

    @SerializedName("events_upload_fail_retry_times")
    public final int LIZIZ;

    @SerializedName("events_upload_fail_retry_delay")
    public final long LIZJ;

    @SerializedName("xbiz_upload_count")
    public final int LIZLLL;

    @SerializedName("xbiz_upload_retry_delay")
    public final long LJ;

    @SerializedName("xbiz_read_file_retry_times")
    public final int LJFF;

    @SerializedName("xbiz_read_file_retry_delay")
    public final long LJI;

    @SerializedName("xbiz_report_publish_params")
    public final boolean LJII;

    @SerializedName("xbiz_outer_file_path_apt")
    public final boolean LJIIIIZZ;

    @SerializedName("xbiz_outer_file_path_apt_2")
    public final boolean LJIIIZ;

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LWZ) {
            return CheckNpe.checkEqual(((C0LWZ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreationXBizConfig$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    public final long LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final long LJIIJ() {
        return this.LJ;
    }

    public C0LWZ() {
        this(ImSdkSlowDbOpCostLimitSettings.DEFAULT, 5, 1000L, 5, 5000L, 5, 1000L, true, true, false);
    }

    public C0LWZ(long j, int i, long j2, int i2, long j3, int i3, long j4, boolean z, boolean z2, boolean z3) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = i2;
        this.LJ = j3;
        this.LJFF = i3;
        this.LJI = j4;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
    }
}
