package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IX9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX9 {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IX9) {
            return CheckNpe.checkEqual(((C0IX9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XPluginPreloadUseRecord:%s,%s,%s,%s,%s", LIZ());
    }

    public C0IX9(long j, long j2, String preloadId, String xPluginId, String version) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = preloadId;
        this.LIZIZ = xPluginId;
        this.LIZJ = j;
        this.LIZLLL = version;
        this.LJ = j2;
    }
}
