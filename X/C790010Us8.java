package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Us8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790010Us8 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C790010Us8) {
            return CheckNpe.checkEqual(((C790010Us8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadBindCoreParams:%s,%s,%s,%s", LIZ());
    }

    public C790010Us8(boolean z, String namePrefix, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(namePrefix, "namePrefix");
        this.LIZ = z;
        this.LIZIZ = namePrefix;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
