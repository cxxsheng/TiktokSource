package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6K implements C039G {
    public final boolean LIZ;
    public final C0N94 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N6K) {
            return CheckNpe.checkEqual(((C0N6K) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VisibilityChangeModel:%s,%s", LIZ());
    }

    public C0N6K(boolean z, C0N94 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = z;
        this.LIZIZ = source;
    }
}
