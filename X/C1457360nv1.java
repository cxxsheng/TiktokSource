package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457360nv1 {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1457360nv1) {
            return CheckNpe.checkEqual(((C1457360nv1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Response:%s,%s", LIZ());
    }

    public C1457360nv1(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = message;
    }
}
