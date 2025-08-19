package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243160iLX {

    @SerializedName("network_control_common_params_downgrade_enable")
    public final boolean LIZ;

    @SerializedName("downgrade_delay_flush_time")
    public final long LIZIZ;

    @SerializedName("sensitive_data_server_limit_time")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243160iLX) {
            return CheckNpe.checkEqual(((C1243160iLX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DowngradeConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C1243160iLX() {
        this(false, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 60000L);
    }

    public C1243160iLX(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
