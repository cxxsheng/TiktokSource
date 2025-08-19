package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0DGI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGI {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DGI) {
            return CheckNpe.checkEqual(((C0DGI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardImageUIUpdate:%s,%s", LIZ());
    }

    public C0DGI() {
        this(true, 0);
    }

    public C0DGI(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
