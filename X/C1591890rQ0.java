package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591890rQ0 {
    public final String LIZ;
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1591890rQ0) {
            return CheckNpe.checkEqual(((C1591890rQ0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ValueNode:%s,%s", LIZ());
    }

    public C1591890rQ0(String nodeName, long j) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        this.LIZ = nodeName;
        this.LIZIZ = j;
    }
}
