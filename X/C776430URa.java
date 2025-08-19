package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* renamed from: X.0URa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776430URa {

    @SerializedName("max_exe_count")
    public final int LIZ;

    @SerializedName("invalid_threshold_milli")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776430URa) {
            return CheckNpe.checkEqual(((C776430URa) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceMonitorConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C776430URa() {
        this(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1000);
    }

    public C776430URa(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
