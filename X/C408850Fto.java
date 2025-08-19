package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408850Fto {

    @SerializedName("show_time_interval")
    public final int LIZ;

    @SerializedName("show_times_in_interval")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408850Fto) {
            return CheckNpe.checkEqual(((C408850Fto) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowFrequency$Companion$ShowFrequencyInfoModel:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C408850Fto() {
        this(0, 0);
    }

    public C408850Fto(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
