package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408270Fss {

    @SerializedName("strategy")
    public final int LIZ;

    @SerializedName("stay_duration_sec")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408270Fss) {
            return CheckNpe.checkEqual(((C408270Fss) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowTabPinTopConfig:%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C408270Fss() {
        this(0, 60L);
    }

    public C408270Fss(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
