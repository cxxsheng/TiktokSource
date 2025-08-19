package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0HMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443920HMd {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("timeout")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C443920HMd) {
            return CheckNpe.checkEqual(((C443920HMd) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UAIDConfigItem:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C443920HMd() {
        this(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public C443920HMd(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
