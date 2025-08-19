package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0URT {
    public volatile long LIZ;
    public volatile String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0URT) {
            return CheckNpe.checkEqual(((C0URT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppContextManager$VersionInfo:%s,%s", LIZ());
    }

    public C0URT() {
        this(-1L, "");
    }

    public C0URT(long j, String versionName) {
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.LIZ = j;
        this.LIZIZ = versionName;
    }
}
