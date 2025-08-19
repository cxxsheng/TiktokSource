package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20299614Oh {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;

    public C20299614Oh() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20299614Oh) {
            return CheckNpe.checkEqual(((C20299614Oh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KSAdjustBar$CaughtState:%s,%s,%s,%s", LIZ());
    }

    public C20299614Oh(int i) {
        this.LIZ = false;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = true;
    }
}
