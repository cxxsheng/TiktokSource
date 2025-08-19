package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320920CbH {
    public final Object LIZ;
    public final Object LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C320920CbH) {
            return CheckNpe.checkEqual(((C320920CbH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PopViewBeClosedParam:%s,%s", LIZ());
    }

    public C320920CbH(InterfaceC19822612aL closerRegistry, InterfaceC19821612aB beClosedRegistry) {
        Intrinsics.checkNotNullParameter(closerRegistry, "closerRegistry");
        Intrinsics.checkNotNullParameter(beClosedRegistry, "beClosedRegistry");
        this.LIZ = closerRegistry;
        this.LIZIZ = beClosedRegistry;
    }
}
