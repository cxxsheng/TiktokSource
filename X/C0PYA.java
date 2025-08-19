package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYA, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYA {
    public final long LIZ;
    public final int LIZIZ;
    public final List<C652880PcR> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PYA) {
            return CheckNpe.checkEqual(((C0PYA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LyricsParseResult:%s,%s,%s", LIZ());
    }

    public C0PYA(long j, int i, List<C652880PcR> info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = info;
    }
}
