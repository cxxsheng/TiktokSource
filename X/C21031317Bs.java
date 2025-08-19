package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.17Bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031317Bs {
    public static final C17E0 LIZJ = new Object() { // from class: X.17E0
    };
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21031317Bs) {
            return CheckNpe.checkEqual(((C21031317Bs) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopReserveOption:%s,%s", LIZ());
    }

    public C21031317Bs(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
