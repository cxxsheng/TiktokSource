package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20300814Ot {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20300814Ot) {
            return CheckNpe.checkEqual(((C20300814Ot) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionTaskManager$DispatchResult:%s,%s,%s", LIZ());
    }

    public C20300814Ot(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
