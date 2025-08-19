package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URU {
    public volatile long LIZ;
    public volatile String LIZIZ;
    public volatile long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URU) {
            return CheckNpe.checkEqual(((C0URU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppContextManager$BussinessVersionInfo:%s,%s,%s", LIZ());
    }

    public C0URU() {
        this(-1L, "", -1L);
    }

    public C0URU(long j, String versionName, long j2) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.LIZ = j;
        this.LIZIZ = versionName;
        this.LIZJ = j2;
    }
}
