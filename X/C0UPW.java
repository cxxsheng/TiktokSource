package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPW {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("samplingRate")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPW) {
            return CheckNpe.checkEqual(((C0UPW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExpMapAB$CpuReportConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C0UPW() {
        this(false, 1.0f);
    }

    public C0UPW(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
