package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711310uWc {
    public final boolean LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1711310uWc) {
            return CheckNpe.checkEqual(((C1711310uWc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SilentData:%s,%s", LIZ());
    }

    public C1711310uWc(boolean z, String silentText) {
        Intrinsics.checkNotNullParameter(silentText, "silentText");
        this.LIZ = z;
        this.LIZIZ = silentText;
    }
}
