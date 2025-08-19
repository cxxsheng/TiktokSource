package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20342314by {
    public static final C20342314by LJI = new C20342314by(true, 3, 0, ImSdkSlowDbOpCostLimitSettings.DEFAULT, PageSessionHandleDelay.DEFAULT, 10);
    public static final C20342314by LJII = new C20342314by(false, 0, 0, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 2000, 0);

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_report_times")
    public final int LIZIZ;

    @SerializedName("sample")
    public final int LIZJ;

    @SerializedName("cycle_interval")
    public final long LIZLLL;
    public final long LJ;

    @SerializedName("report_dead_loop")
    public int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final void LJI() {
        this.LJFF = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20342314by) {
            return CheckNpe.checkEqual(((C20342314by) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerformanceConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C20342314by() {
        this(false, 0, 0, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 2000L, 0);
    }

    public C20342314by(boolean z, int i, int i2, long j, long j2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = i3;
    }
}
