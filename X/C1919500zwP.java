package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919500zwP {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("retry_times")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919500zwP) {
            return CheckNpe.checkEqual(((C1919500zwP) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMStreakScreenShotUploadRetrySettings$RetryConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1919500zwP() {
        this(true, 1);
    }

    public C1919500zwP(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
