package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03BZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BZ {

    @SerializedName("report_flags")
    public final int LIZ;

    @SerializedName("sample_rate")
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03BZ) {
            return CheckNpe.checkEqual(((C03BZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlockReportConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C03BZ() {
        this(0, 0.2f);
    }

    public C03BZ(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
