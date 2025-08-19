package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241230iIQ {

    @SerializedName("enable_tracker")
    public final boolean LIZ;

    @SerializedName("sample_rate")
    public final int LIZIZ;

    @SerializedName("perf_sample_rate")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1241230iIQ) {
            return CheckNpe.checkEqual(((C1241230iIQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RomaSchemaConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1241230iIQ() {
        this(false, 0, 0);
    }

    public C1241230iIQ(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
