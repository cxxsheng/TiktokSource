package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919850zwy {
    public boolean LIZ;
    public boolean LIZIZ;
    public final int LIZJ;

    public C1919850zwy() {
        this(false, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919850zwy) {
            return CheckNpe.checkEqual(((C1919850zwy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollToEndToken:%s,%s,%s", LIZ());
    }

    public C1919850zwy(boolean z, boolean z2, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? true : z2;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = 0;
    }
}
