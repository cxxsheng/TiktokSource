package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.192F, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C192F implements InterfaceC374620Efh {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192F) {
            return CheckNpe.checkEqual(((C192F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdV1CardVM$CardVisibleEvent:%s,%s", LIZ());
    }

    public C192F(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
