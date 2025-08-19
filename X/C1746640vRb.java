package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746640vRb {

    @SerializedName("error_code")
    public final String LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    @SerializedName("max_retry_times")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1746640vRb) {
            return CheckNpe.checkEqual(((C1746640vRb) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ABMediaMessageFailureOpt$RetryConfig:%s,%s,%s", LIZLLL());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1746640vRb(String errorCode, long j, int i) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.LIZ = errorCode;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
