package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959610ayC {

    @SerializedName("event_receive_cost_limit")
    public final int LIZ;

    @SerializedName("report_interval")
    public final int LIZIZ;

    @SerializedName("max_evil_length")
    public final long LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959610ayC) {
            return CheckNpe.checkEqual(((C959610ayC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputBlockMonitorConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C959610ayC() {
        this(300, LivePhotoEditExperiments.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C959610ayC(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
