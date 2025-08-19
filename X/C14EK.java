package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14EK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EK {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14EK) {
            return CheckNpe.checkEqual(((C14EK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMOtherTabChangeInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C14EK(int i, int i2, String fromTabId, String parentTabId, boolean z) {
        Intrinsics.checkNotNullParameter(fromTabId, "fromTabId");
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = fromTabId;
        this.LIZLLL = parentTabId;
        this.LJ = z;
    }
}
