package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0BQM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BQM {

    @SerializedName("enable_mock")
    public boolean LIZ;

    @SerializedName("delay_time")
    public long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0BQM) {
            return CheckNpe.checkEqual(((C0BQM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvOtherResourceDelayDownloadConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0BQM() {
        this(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C0BQM(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
