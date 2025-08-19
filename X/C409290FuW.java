package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409290FuW {
    public final C409280FuV LIZ;
    public boolean LIZIZ = false;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409290FuW) {
            return CheckNpe.checkEqual(((C409290FuW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FullPathInfo:%s,%s", LIZ());
    }

    public C409290FuW(C409280FuV c409280FuV) {
        this.LIZ = c409280FuV;
    }
}
