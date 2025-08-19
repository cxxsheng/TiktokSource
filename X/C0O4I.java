package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O4I<T> {
    public final C0O4K<T> LIZ;
    public final C0O4J<T> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0O4I) {
            return CheckNpe.checkEqual(((C0O4I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ComponentStateInfo:%s,%s", LIZ());
    }

    public C0O4I(C0O4K<T> stateInfo, C0O4J<T> component) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = stateInfo;
        this.LIZIZ = component;
    }
}
