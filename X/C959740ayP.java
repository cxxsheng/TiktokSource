package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959740ayP {
    public final int LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959740ayP) {
            return CheckNpe.checkEqual(((C959740ayP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevMatchMessageTrayUpdateData:%s,%s", LIZ());
    }

    public C959740ayP(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
