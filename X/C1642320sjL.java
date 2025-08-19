package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0sjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642320sjL {
    public final long LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1642320sjL) {
            return CheckNpe.checkEqual(((C1642320sjL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftContext$DefaultGiftStruct:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1642320sjL() {
        this(0L, 0, 0);
    }

    public C1642320sjL(long j, int i, int i2) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
