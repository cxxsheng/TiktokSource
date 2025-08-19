package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532770KoC {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C532770KoC) {
            return CheckNpe.checkEqual(((C532770KoC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageXUtil$CompressResponse:%s,%s", LIZ());
    }

    public C532770KoC(boolean z, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = z;
        this.LIZIZ = message;
    }
}
