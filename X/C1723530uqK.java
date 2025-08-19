package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723530uqK {
    public final InterfaceC1723540uqL LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1723530uqK) {
            return CheckNpe.checkEqual(((C1723530uqK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PriorityRecord:%s,%s", LIZ());
    }

    public C1723530uqK(InterfaceC1723540uqL priority, int i) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.LIZ = priority;
        this.LIZIZ = i;
    }
}
