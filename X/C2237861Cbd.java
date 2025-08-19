package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237861Cbd {
    public final long LIZ;
    public final long LIZIZ;
    public final C2237871Cbe LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2237861Cbd) {
            return CheckNpe.checkEqual(((C2237861Cbd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BlankCheckCallbacks$BlankCheck:%s,%s,%s", LIZ());
    }

    public C2237861Cbd() {
        this(0L, 0L, new C2237871Cbe(0));
    }

    public C2237861Cbd(long j, long j2, C2237871Cbe checkResult) {
        Intrinsics.checkNotNullParameter(checkResult, "checkResult");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = checkResult;
    }
}
