package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959670ayI {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959670ayI) {
            return CheckNpe.checkEqual(((C959670ayI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IPPort:%s,%s", LIZ());
    }

    public C959670ayI(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
