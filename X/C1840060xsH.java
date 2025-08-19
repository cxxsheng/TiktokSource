package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840060xsH {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1840060xsH) {
            return CheckNpe.checkEqual(((C1840060xsH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageConfig:%s,%s", LIZ());
    }

    public C1840060xsH() {
        this(false, 25);
    }

    public C1840060xsH(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
