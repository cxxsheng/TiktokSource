package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wa2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790310wa2 {
    public final List<C1790490waK> LIZ;
    public final List<C1790480waJ> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790310wa2) {
            return CheckNpe.checkEqual(((C1790310wa2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DomainDefaultConfig:%s,%s", LIZ());
    }

    public C1790310wa2(List<C1790490waK> defaultRegisterComponents, List<C1790480waJ> defaultRegisterStrategies) {
        Intrinsics.checkNotNullParameter(defaultRegisterComponents, "defaultRegisterComponents");
        Intrinsics.checkNotNullParameter(defaultRegisterStrategies, "defaultRegisterStrategies");
        this.LIZ = defaultRegisterComponents;
        this.LIZIZ = defaultRegisterStrategies;
    }
}
