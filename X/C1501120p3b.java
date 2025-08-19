package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501120p3b {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1501120p3b) {
            return CheckNpe.checkEqual(((C1501120p3b) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PetInviteCache$InviteUpdateDetailReason:%s,%s,%s", LIZ());
    }

    public C1501120p3b(int i, int i2, String newWaterLine) {
        Intrinsics.checkNotNullParameter(newWaterLine, "newWaterLine");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = newWaterLine;
    }
}
