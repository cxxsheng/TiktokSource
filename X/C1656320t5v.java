package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656320t5v {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1656320t5v) {
            return CheckNpe.checkEqual(((C1656320t5v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompilationSeenEvent:%s,%s,%s", LIZ());
    }

    public C1656320t5v(String mixId, String aid, long j) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = mixId;
        this.LIZIZ = aid;
        this.LIZJ = j;
    }
}
