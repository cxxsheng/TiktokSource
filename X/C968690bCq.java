package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968690bCq {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968690bCq) {
            return CheckNpe.checkEqual(((C968690bCq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RegistryVerifyMobParams:%s,%s,%s,%s", LIZ());
    }

    public C968690bCq(int i, int i2, long j, String cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = cause;
    }
}
