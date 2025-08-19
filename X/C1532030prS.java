package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0prS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532030prS {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1532030prS) {
            return CheckNpe.checkEqual(((C1532030prS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceInfo:%s,%s,%s,%s", LIZ());
    }

    public C1532030prS(boolean z, String resFrom, long j, boolean z2) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        this.LIZ = z;
        this.LIZIZ = resFrom;
        this.LIZJ = j;
        this.LIZLLL = z2;
    }
}
