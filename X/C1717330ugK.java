package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717330ugK {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1717330ugK) {
            return CheckNpe.checkEqual(((C1717330ugK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CanShowData:%s,%s", LIZ());
    }

    public C1717330ugK(boolean z, String cannotShowReason) {
        Intrinsics.checkNotNullParameter(cannotShowReason, "cannotShowReason");
        this.LIZ = z;
        this.LIZIZ = cannotShowReason;
    }
}
