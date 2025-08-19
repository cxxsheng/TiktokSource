package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790920wb1 {
    public final InterfaceC1790950wb4 LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1790920wb1) {
            return CheckNpe.checkEqual(((C1790920wb1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TagPriority:%s,%s", LIZ());
    }

    public C1790920wb1(InterfaceC1790950wb4 component, int i) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = i;
    }
}
