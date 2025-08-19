package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961940b1x {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961940b1x) {
            return CheckNpe.checkEqual(((C961940b1x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSelectState:%s,%s", LIZ());
    }

    public C961940b1x(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = message;
    }
}
