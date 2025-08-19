package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAF {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UAF) {
            return CheckNpe.checkEqual(((C0UAF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideShowEvent:%s,%s,%s,%s", LIZ());
    }

    public C0UAF(int i, String enterMethod, boolean z, boolean z2, int i2) {
        z2 = (i2 & 2) != 0 ? false : z2;
        i = (i2 & 4) != 0 ? -1 : i;
        enterMethod = (i2 & 8) != 0 ? "" : enterMethod;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = enterMethod;
    }
}
